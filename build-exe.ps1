# Dong goi game thanh mot file dist\ChickenInvaders.exe, nguoi choi khong can cai Java.
# Chay: powershell -ExecutionPolicy Bypass -File build-exe.ps1
# (Viet khong dau vi PowerShell 5.1 doc sai file UTF-8 khong co BOM.)
$ErrorActionPreference = 'Stop'
Set-Location -LiteralPath $PSScriptRoot

function Assert-LastExit($step) { if ($LASTEXITCODE -ne 0) { throw "$step that bai (ma loi $LASTEXITCODE)" } }

$jpackage = Get-Command jpackage -ErrorAction SilentlyContinue
if (-not $jpackage) { throw 'Khong tim thay jpackage. Hay cai JDK 17 tro len va them thu muc bin vao PATH.' }
$jdk = Split-Path $jpackage.Source
$csc = "$env:WINDIR\Microsoft.NET\Framework64\v4.0.30319\csc.exe"

$work = 'target\exe'
if (Test-Path $work) { Remove-Item $work -Recurse -Force }
New-Item -ItemType Directory -Force "$work\classes", "$work\input", 'dist' | Out-Null

Write-Host '[1/4] Bien dich va tao jar'
& "$jdk\javac" -encoding UTF-8 -sourcepath src/main/java -d "$work\classes" src/main/java/com/mycompany/giaoan/Giaoan.java
Assert-LastExit 'javac'
Copy-Item src\main\java\Picture, src\main\java\Sound "$work\classes" -Recurse
& "$jdk\jar" --create --file "$work\input\giaoan.jar" --main-class com.mycompany.giaoan.Giaoan -C "$work\classes" .
Assert-LastExit 'jar'

Write-Host '[2/4] Tao icon tu enemy.png'
Add-Type -AssemblyName System.Drawing, System.IO.Compression.FileSystem
$src = [Drawing.Image]::FromFile("$PSScriptRoot\src\main\java\Picture\enemy.png")
$bmp = New-Object Drawing.Bitmap 256, 256
$g = [Drawing.Graphics]::FromImage($bmp)
$g.InterpolationMode = 'NearestNeighbor'
$g.PixelOffsetMode = 'Half'
$g.DrawImage($src, 3, 3, 250, 250)
$png = New-Object IO.MemoryStream
$bmp.Save($png, [Drawing.Imaging.ImageFormat]::Png)
$g.Dispose(); $bmp.Dispose(); $src.Dispose()
# File .ico: 6 byte dau + 16 byte mo ta anh (kich thuoc 0 nghia la 256) + du lieu PNG
$ico = New-Object IO.MemoryStream
$w = New-Object IO.BinaryWriter $ico
$w.Write([byte[]](0, 0, 1, 0, 1, 0,  0, 0, 0, 0, 1, 0, 32, 0))
$w.Write([uint32]$png.Length)
$w.Write([uint32]22)
$w.Write($png.ToArray())
[IO.File]::WriteAllBytes("$PSScriptRoot\$work\game.ico", $ico.ToArray())

Write-Host '[3/4] Dong goi kem Java (jpackage)'
& "$jdk\jpackage" --type app-image --name ChickenInvaders --icon "$work\game.ico" --input "$work\input" --main-jar giaoan.jar `
    --add-modules java.desktop --jlink-options '--strip-debug --no-header-files --no-man-pages --compress=2' --dest "$work\image"
Assert-LastExit 'jpackage'

Write-Host '[4/4] Gop thanh mot file exe'
[IO.Compression.ZipFile]::CreateFromDirectory("$PSScriptRoot\$work\image\ChickenInvaders", "$PSScriptRoot\$work\app.zip")
Set-Content "$work\Launcher.cs" -Encoding UTF8 -Value @'
using System; using System.Diagnostics; using System.IO; using System.IO.Compression; using System.Reflection;
static class Launcher {
    static void Main() {
        var asm = Assembly.GetExecutingAssembly();
        // Moi lan build co ma rieng, nen ban moi khong dung nham file cua ban cu
        var dir = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData),
            "ChickenInvaders", asm.ManifestModule.ModuleVersionId.ToString("N"));
        if (!Directory.Exists(dir)) {
            // Giai nen ra thu muc tam roi moi doi ten, de lan chay bi ngat giua chung khong de lai ban hong
            var tmp = dir + "." + Process.GetCurrentProcess().Id;
            using (var zip = new ZipArchive(asm.GetManifestResourceStream("app.zip"))) zip.ExtractToDirectory(tmp);
            Directory.Move(tmp, dir);
        }
        Process.Start(new ProcessStartInfo(Path.Combine(dir, "ChickenInvaders.exe")) { UseShellExecute = false, WorkingDirectory = dir });
    }
}
'@
& $csc /nologo /target:winexe /out:dist\ChickenInvaders.exe "/win32icon:$work\game.ico" "/resource:$work\app.zip,app.zip" `
    /r:System.IO.Compression.dll /r:System.IO.Compression.FileSystem.dll "$work\Launcher.cs"
Assert-LastExit 'csc'

Write-Host "Xong: $PSScriptRoot\dist\ChickenInvaders.exe"
