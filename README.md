<div align="center">

<img src="documents/images/logo.png" alt="Logo Chicken Invaders" width="160">

# Chicken Invaders

Game bắn gà cho hai người chơi trên cùng một máy.<br>
Đồ án cho bộ môn Lập trình Java.<br>
<sub>Tham khảo theo <a href="https://zetcode.com/javagames/spaceinvaders/">Java Space Invaders của ZetCode</a></sub>

![Java 17](https://img.shields.io/badge/Java-17-E76F00)
![Java Swing](https://img.shields.io/badge/GUI-Java%20Swing-5382A1)
![Build: Maven](https://img.shields.io/badge/Build-Maven-C71A36)
![Windows 64-bit](https://img.shields.io/badge/Windows-64--bit-0078D4)
[![License: MIT](https://img.shields.io/badge/License-MIT-2E7D32)](LICENSE)

[Tính năng](#tính-năng) •
[Cài đặt](#cài-đặt) •
[Sử dụng](#sử-dụng) •
[Cấu trúc dự án](#cấu-trúc-dự-án) •
[Xử lý sự cố](#xử-lý-sự-cố)

</div>

---

## Ảnh minh họa

![Trận đấu](documents/images/tran-dau.png)

| Màn hình chờ | Chờ hồi sinh |
|:---:|:---:|
| ![Hướng dẫn và sẵn sàng](documents/images/huong-dan.png) | ![Chờ hồi sinh](documents/images/hoi-sinh.png) |
| **Kết thúc hiệp** | **Kết thúc trận** |
| ![Kết thúc hiệp](documents/images/ket-thuc-hiep.png) | ![Kết thúc trận](documents/images/ket-thuc-tran.png) |

## Tính năng

- Hai người chơi cùng lúc trên một máy, mỗi đội một nửa màn hình
- Đấu 3 hiệp (Best of 3) theo cài đặt mặc định và tự đếm số hiệp thắng của mỗi đội
- Cơ chế quá giờ (Sudden Death) khi hết giờ mà cả hai đội còn sống
- Lên cấp khi diệt hết đàn gà trên màn hình, cấp càng cao gà thì tỷ lệ thả bom càng dày và điểm trên mỗi gà càng cao (hệ số điểm = cấp hiện tại)
- Hiện thứ hạng và khoảng cách điểm giữa hai đội ngay trong lúc chơi
- Âm thanh báo bắt đầu, thời gian còn lại và kết thúc hiệp
- Đóng gói được thành một file `.exe`, người chơi không cần cài Java

## Công nghệ

| Thành phần | Sử dụng |
|---|---|
| Ngôn ngữ | Java 17 |
| Giao diện | Java Swing, Graphics2D |
| Âm thanh | Java Sound (`javax.sound.sampled`) |
| Xử lý song song | Mỗi đội chạy trên một `Thread` riêng, thêm một `Thread` vẽ màn hình |
| Build | Maven, không dùng thư viện ngoài |
| Đóng gói | `jpackage` và script PowerShell |

## Cài đặt

### Yêu cầu

- Windows 10 hoặc 11, bản 64-bit
- [JDK 17](https://adoptium.net/temurin/releases/?version=17) trở lên
- [NetBeans](https://netbeans.apache.org) hoặc [VS Code](https://code.visualstudio.com), không bắt buộc nếu chạy bằng dòng lệnh

Nếu chỉ muốn chơi, tải [ChickenInvaders.exe](https://github.com/phathung2003/chicken-invader/releases/latest/download/ChickenInvaders.exe) rồi nhấp đúp để mở, không cần cài gì thêm.

### Bước 1: Tải mã nguồn

Cài [Git](https://git-scm.com/downloads), mở PowerShell tại thư mục muốn lưu rồi chạy:

```powershell
git clone https://github.com/phathung2003/chicken-invader.git
cd chicken-invader
```

Nếu không dùng Git, nhấn **Code > Download ZIP** trên trang GitHub của dự án rồi giải nén.

> [!NOTE]
> Tên gốc của đồ án là "giaoan", nên project Maven và package chính đều mang tên này.

### Bước 2: Chạy game

Chọn một trong ba cách sau.

**Cách 1: NetBeans.** Chọn **File > Open Project**, mở thư mục dự án rồi nhấn **Run** (<kbd>F6</kbd>).

**Cách 2: VS Code.** Cài [Extension Pack for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack), mở thư mục dự án, mở file `Giaoan.java` rồi nhấn **Run** phía trên hàm `main`.

**Cách 3: Dòng lệnh.** Mở PowerShell tại thư mục dự án rồi chạy:

```powershell
javac -encoding UTF-8 -sourcepath src/main/java -d target/classes src/main/java/com/mycompany/giaoan/Giaoan.java
java -cp "target/classes;src/main/java" com.mycompany.giaoan.Giaoan
```

### Bước 3: Tạo file exe

Bỏ qua bước này nếu chỉ muốn chạy từ mã nguồn. Mở PowerShell tại thư mục dự án rồi chạy:

```powershell
powershell -ExecutionPolicy Bypass -File build-exe.ps1
```

Kết quả là `dist\ChickenInvaders.exe`, khoảng 33 MB, đã kèm sẵn Java. Chỉ cần gửi đúng một file này cho người chơi.

> [!NOTE]
> Lần đầu mở, game giải nén khoảng 47 MB vào `%LOCALAPPDATA%\ChickenInvaders`. Mỗi bản build dùng một thư mục con riêng. Có thể xóa cả thư mục này khi game đang tắt, lần mở sau game sẽ tự giải nén lại.

## Sử dụng

### Điều khiển
> Theo mặc định

| | Sang trái | Sang phải | Bắn / Sẵn sàng |
|---|:---:|:---:|:---:|
| Đội đỏ (Player 1) | <kbd>Z</kbd> | <kbd>C</kbd> | <kbd>X</kbd> |
| Đội xanh (Player 2) | <kbd>←</kbd> | <kbd>→</kbd> | <kbd>↓</kbd> |

| Phím | Chức năng |
|---|---|
| <kbd>Enter</kbd> | Sang hiệp mới sau khi hiệp trước kết thúc |
| <kbd>Space</kbd> | Chơi lại từ đầu sau khi trận đấu kết thúc |

> [!WARNING]
> Tắt Unikey hoặc bộ gõ tiếng Việt trước khi chơi để game nhận đúng phím.

### Bắt đầu trận đấu

1. Mở game, xem phần hướng dẫn trên màn hình của mỗi đội.
2. Cả hai đội nhấn phím bắn để sẵn sàng.
3. Chờ đếm ngược 3 giây, hiệp đấu bắt đầu.

### Luật chơi
> Theo mặc định

| Mục | Quy định |
|---|---|
| Thắng hiệp | Đội nhiều điểm hơn khi hiệp kết thúc |
| Thắng trận | Đội thắng 2 hiệp trước |
| Thời gian | 90 giây chính thức mỗi hiệp |
| Số mạng | 3 mạng mỗi hiệp |
| Mất mạng | Trúng bom hoặc để gà chạm đất. Hồi sinh lại sau 5 giây |
| Điểm | Bắn trúng gà ở vị trí càng cao với cấp càng lớn thì càng nhiều điểm, bắn trượt bị trừ điểm |
| Bắn | Mỗi lần chỉ bắn một viên đạn, muốn bắn viên tiếp theo phải chờ viên trước trúng hoặc bay hết màn hình |
| Sudden Death | Hết giờ mà cả hai đội còn sống thì đấu thêm 90 giây, mỗi đội chỉ còn 1 mạng |

Khi một đội hết mạng, đội còn lại vẫn chơi tiếp để ghi điểm cho đến khi hết giờ hoặc hết mạng.

### Đổi thông số game

Các thông số nằm trong `src/main/java/Config/Setting.java`. Sửa xong thì chạy lại từ bước 2.

| Thông số | Ý nghĩa | Mặc định |
|---|---|---|
| `redName`,  | Tên người chơi (Đội đỏ) | `Player 1` |
| `blueName` | Tên người chơi (Đội xanh) | `Player 2` |
| `BO` | Số hiệp tối đa của trận | 3 |
| `LIFE` | Số mạng của mỗi đội | 3 |
| `TIME`| Thời gian chính (giây) | 90 |
| `OVERTIME` | Thời gian quá giờ Sudden Death (giây) | 90 |
| `ROWS` | Số hàng gà | 3|
| `ALIEN_PER_ROW` | Số gà mỗi hàng | 11 |

## Cấu trúc dự án

```text
.
├── pom.xml                        # Cấu hình Maven
├── build-exe.ps1                  # Script tạo file exe
├── documents/
│   ├── images/                    # Ảnh dùng trong README
│   └── licenses/                  # Giấy phép của mã nguồn tham khảo
└── src/
    ├── main/java/                 # Mã nguồn
    │   ├── com/mycompany/giaoan/  # Điểm bắt đầu của chương trình
    │   ├── Main/                  # Vòng lặp game, luật chơi, nhận phím
    │   ├── Object/                # Người chơi, gà, đạn, bom
    │   ├── Assest/                # Cửa sổ, điểm số, đồng hồ, thông báo, âm thanh
    │   ├── Config/                # Thông số game (màu chữ, đường dẫn ảnh và âm thanh)
    │   ├── Picture/               # Hình ảnh
    │   └── Sound/                 # Âm thanh
    └── test/java/                 # Ảnh, âm thanh cũ và file thử Thread
```

| Lớp | Nhiệm vụ |
|---|---|
| `Giaoan` | Khởi động chương trình |
| `GameFrame` | Tạo cửa sổ game |
| `Board` | Vẽ màn hình, quản lý hiệp đấu và đếm ngược |
| `Mechanic` | Luật chơi của từng đội: di chuyển, va chạm, tính điểm, thời gian |
| `Keyboard` | Nhận phím của hai đội |
| `Spawn` | Tạo đàn gà |
| `Score` | Điểm, cấp, thứ hạng, số hiệp thắng |
| `Introduce` | Hướng dẫn, thông báo thắng thua |
| `Notification` | Thông báo thắng thua |
| `PlaySound` | Phát âm thanh |
| `Setting` | Thông số game |
| `Resources` | Ảnh và âm thanh |
## Xử lý sự cố

| Hiện tượng | Cách xử lý |
|---|---|
| Nhấn phím không có tác dụng | Tắt Unikey, nhấn chuột vào cửa sổ game rồi thử lại. |
| Cửa sổ game tràn ra ngoài màn hình | Game cần vùng hiển thị ít nhất 1360 × 768. Giảm **Scale** trong **Settings > System > Display** của Windows. |
| Windows hiện cảnh báo SmartScreen khi mở file exe | File chưa có chữ ký số. Chọn **More info > Run anyway**. |
| Báo `NullPointerException` ở `ImageIcon` khi chạy bằng dòng lệnh | Java không tìm thấy hình ảnh. Chạy tại thư mục dự án và giữ đủ `-cp "target/classes;src/main/java"`. |
| Build báo `invalid target release: 17` | Đang dùng JDK cũ hơn 17. Cài JDK 17 và sửa biến môi trường `JAVA_HOME` trỏ tới bản này. |
| Script báo `Khong tim thay jpackage` | Cài JDK 17 trở lên và thêm thư mục `bin` của JDK vào `PATH`. |
| PowerShell báo `running scripts is disabled on this system` | Chạy script bằng đúng lệnh ở bước 3, có `-ExecutionPolicy Bypass`. |

## Tác giả

**Nguyễn Phát Hưng**

Đồ án hoàn thành ngày 07/08/2023.
<br>Cảm ơn Nguyễn Minh Trí đã hỗ trợ về mặt kỹ thuật, hình ảnh và [chơi thử](https://www.facebook.com/reel/3116621615140095), cùng Huỳnh Thiện Thệ đã tham gia [chơi thử](https://www.facebook.com/reel/3116621615140095).

## Giấy phép

Mã nguồn được phát hành theo [giấy phép MIT](LICENSE).

Một phần mã nguồn phát triển từ [Java Space Invaders](https://github.com/janbodnar/Java-Space-Invaders) của Jan Bodnar, phát hành theo [giấy phép BSD 2-Clause](documents/licenses/zetcode-space-invaders.txt).
