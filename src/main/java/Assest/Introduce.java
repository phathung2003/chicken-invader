package Assest;

import Config.checkStats;
import Config.FontColor;
import Config.Setting;

import java.awt.*;


public class Introduce extends checkStats implements FontColor, Setting{

    private int width;
    private boolean resetAll = false;
    private Graphics graphic;


    
    //Constructor
    public Introduce(){
        resetAll = false;
    }
    
    
    //Trạng thái reset
    public boolean getResetAll(){
        return resetAll;
    }
    
    
    
    public void draw(Graphics graphic, int round, int red, int blue) {
        this.graphic = graphic;
        graphic.setColor(Color.white);
	graphic.setFont(new Font("MV Boli",Font.BOLD,titleSize ));
                       
        //Vẽ đường: drawLine(x1,y1,x2,y2) [x1,y1]: Tọa độ bắt đầu, [x2,y2]: Tọa độ thứ 2
        //g.drawLine(WINDOW_WIDTH/2, 0, WINDOW_WIDTH/2, WINDOW_HEIGHT);
	
        //Tiêu đề
        width = graphic.getFontMetrics().stringWidth(title);        
        graphic.drawString(title,WINDOW_WIDTH/2 - width/2, titleSize);
            
        //Có SubTitle
        if(!subTitle.equals("") && !Showcase){
            subTitle();
            drawBO_Match(true,round, red, blue);
        }
        
        //Chế độ Showcase
        else if(Showcase){
            Showcase();
            drawBO_Match(true,round, red, blue);
        }
        
        //Còn lại
        else{
            drawBO_Match(false,round, red, blue);
        }
    }
    
    public void showTutorial(){
        //Hướng dẫn chơi
        if(TUTORIAL){
            tutorial(1);
            tutorial(2);
            readyKey(keyRedShoot, keyBlueShoot, true);
        }
        else{
            readyKey(keyRedShoot, keyBlueShoot, false);
        }
    }
    
    
    
    
    private void drawBO_Match(boolean SubTitle,int round, int red, int blue){
        redSide(red);
        blueSide(blue);
        
        graphic.setFont(new Font("Comic Sans MS",Font.BOLD,subTitleSize));
        graphic.setColor(Color.WHITE);
        String BO_Match = String.format("Best Of: %1d - Round: %2d ",BO,round);
        String tieBreak = " [TieBreaker]";
        
        int width = graphic.getFontMetrics().stringWidth(BO_Match);
        int widthTB = width + graphic.getFontMetrics().stringWidth(tieBreak);
        int height = titleSize + subTitleSize*2;
        
        if(SubTitle){
            height += subTitleSize*2;
        }
        
        //Vẽ bảng chỉ số
        if(round == BO && BO > 1 && BO % 2 != 0){
            graphic.drawString(BO_Match,WINDOW_WIDTH/2 - widthTB/2, height);
            graphic.setColor(Color.RED);
            graphic.drawString(" [TieBreaker]",WINDOW_WIDTH/2 - widthTB/2 + width, height);
        }
            
        else{
            graphic.setColor(Color.WHITE);
            graphic.drawString(BO_Match,WINDOW_WIDTH/2 - width/2, height);
        }
        
        
        //Tên người thắng
        if(((red == (int)(BO/2) + 1) || (blue == (int)(BO)/2 + 1))){
            
            String win = " Wins the match !";
            int winWidth = graphic.getFontMetrics().stringWidth(win);
            height += subTitleSize*2;
            
            if (red == (int)(BO/2) + 1){
                width = graphic.getFontMetrics().stringWidth(redName);
                redWin(height, winWidth, width);
            }
            
            else{
                width = graphic.getFontMetrics().stringWidth(blueName); 
                blueWin(height, winWidth, width);
            }
            
            graphic.setColor(golden);
            graphic.drawString(win,WINDOW_WIDTH/2 - (width+winWidth)/2 + width, height);
            
            if(!resetAll){
                resetAll = true;  
            }

        }
    }
    
    
    //Tên + Điểm
    private void redSide(int score){
        graphic.setFont(new Font("Comic Sans MC",Font.BOLD,subTitleSize));
        width = graphic.getFontMetrics().stringWidth("TEAM RED");
        
        //Tên đội
        //g.fillRect(Điểm chiều dài bắt dầu (x) ,y,Chiều dài hình chữ nhật, Chiều rộng hình chữ nhật)
        graphic.setColor(Color.red);
        graphic.fillRect(startPositionRedTeam, titleSize + subTitleSize, startPositionRedTeam + width , subTitleSize*2 - 10);
        
        graphic.setColor(Color.WHITE);
        graphic.drawString("TEAM RED",startPositionRedTeam + 10, titleSize + subTitleSize*2);
        
        //Score
        graphic.setFont(new Font("Segoe Print",Font.BOLD,subTitleSize + 20));
        graphic.drawString(String.valueOf(score), titleSize + startPositionRedTeam + 10 + width , titleSize + subTitleSize*2 + 10);
        graphic.setFont(new Font("Comic Sans MC",Font.BOLD,subTitleSize));
        
        //Tên người chơi
        width = graphic.getFontMetrics().stringWidth(redName);
        graphic.setColor(Color.WHITE);
        graphic.fillRect(startPositionRedTeam, titleSize + subTitleSize*3, startPositionRedTeam + width , subTitleSize*2 - 10);        
        graphic.setColor(Color.BLACK);
        graphic.drawString(redName,startPositionRedTeam + 10, titleSize + subTitleSize*4);
    }
    
    private void blueSide(int score){
        graphic.setFont(new Font("Comic Sans MC",Font.BOLD,subTitleSize));
        width = graphic.getFontMetrics().stringWidth("TEAM BLUE");
        
        //Tên đội
        //g.fillRect(Điểm chiều dài bắt dầu (x) ,y,Chiều dài hình chữ nhật, Chiều rộng hình chữ nhật)
        graphic.setColor(Color.BLUE);
        graphic.fillRect(WINDOW_WIDTH - width - 40, titleSize + subTitleSize, 20 + width , subTitleSize*2 - 10);
        
        graphic.setColor(Color.WHITE);
        graphic.drawString("TEAM BLUE",WINDOW_WIDTH - width - 30, titleSize + subTitleSize*2);
        
        //Điểm người chơi
        graphic.setFont(new Font("Segoe Print",Font.BOLD,subTitleSize + 20));
        graphic.drawString(String.valueOf(score), WINDOW_WIDTH - width - 90, titleSize + subTitleSize*2 + 10);
        
        graphic.setFont(new Font("Comic Sans MC",Font.BOLD,subTitleSize));
        //Tên người chơi
        width = graphic.getFontMetrics().stringWidth(blueName);
        graphic.setColor(Color.WHITE);
        graphic.fillRect(WINDOW_WIDTH - width - 40, titleSize + subTitleSize*3, 20 + width , subTitleSize*2 - 10);        
        graphic.setColor(Color.BLACK);
        graphic.drawString(blueName,WINDOW_WIDTH - width - 30, titleSize + subTitleSize*4);
    }
    
    
    //Tên người thắng
    private void redWin(int height, int winWidth, int width){
        graphic.setColor(Color.RED);
        graphic.drawString(redName,WINDOW_WIDTH/2 - (width+winWidth)/2, height);
    }
    
    private void blueWin(int height, int winWidth, int width){
        graphic.setColor(lightBlue);
        graphic.drawString(blueName,WINDOW_WIDTH/2 - (width+winWidth)/2, height);
    }
    
    
    
    private void subTitle(){
        //SubTitle
        graphic.setFont(new Font("Comic Sans MS",Font.BOLD,subTitleSize));
        width = graphic.getFontMetrics().stringWidth(subTitle);
        
        //g.fillRect(Điểm chiều dài bắt dầu (x) ,y,Chiều dài hình chữ nhật, Chiều rộng hình chữ nhật)
        graphic.setColor(Color.WHITE);
        graphic.fillRect(WINDOW_WIDTH/2 - width/2 - 10, titleSize + subTitleSize, 20 + width , subTitleSize*2 - 10);
        
        graphic.setColor(Color.BLACK);
        graphic.drawString(subTitle,WINDOW_WIDTH/2 - width/2, titleSize + subTitleSize*2);
    }
    
    private void Showcase(){
        graphic.setFont(new Font("Monotype Corsiva",Font.BOLD,subTitleSize));
        String title = String.format("Showcase Mode");
        width = graphic.getFontMetrics().stringWidth(title);
        
        graphic.setColor(Color.WHITE);
        graphic.fillRect(WINDOW_WIDTH/2 - width/2 - 10, titleSize + subTitleSize, 20 + width , subTitleSize*2 - 10);
        
        graphic.setColor(Color.RED);
        graphic.drawString(title,WINDOW_WIDTH/2 - width/2, titleSize + subTitleSize*2);
    }
    
    
    //Hướng dẫn
    private void tutorial(int player){
        String left = "", right = "", shoot = "";
        int startPosition = 0;
        
        if(player == 1){
            left = keyRedLeft;
            right = keyRedRight;
            shoot = keyRedShoot;
            startPosition = startPositionRedTeam;
        }
        if(player == 2){
            left = keyBlueLeft;
            right = keyBlueRight;
            shoot = keyBlueShoot;
            startPosition = startPositionBlueTeam;
        }
        

        //How to Play
        graphic.setFont(new Font("Comic Sans MS",Font.BOLD,titleSize));
        if(player == 1){
            graphic.setColor(Color.RED);
        }
        if(player == 2){
            graphic.setColor(lightBlue);
        }

        
        String howToPlay = "HOW TO PLAY";
        width = graphic.getFontMetrics().stringWidth(howToPlay);
        graphic.drawString(howToPlay, startPosition + GAME_WIDTH/2 - width/2, gameStartHeight + titleSize + 10);
        

        //Press Key
        graphic.setColor(Color.WHITE);
        graphic.setFont(new Font("Comic Sans MS", Font.PLAIN, titleSize));
        
        //Di chuyển trái
        String moveLeft = "Move Left: Press ";
        int leftWidth = graphic.getFontMetrics().stringWidth(moveLeft);
        graphic.drawString(moveLeft, startPosition + 20, gameStartHeight + titleSize*3 + 10);
        
        //Di chuyển phải
        String moveRight = "Move Right: Press ";
        int rightWidth = graphic.getFontMetrics().stringWidth(moveRight);
        graphic.drawString(moveRight, startPosition + 20, gameStartHeight + titleSize*5 + 10);
        
        //Bắn
        String shooting = "Shooting: Press ";
        int shootWidth = graphic.getFontMetrics().stringWidth(shooting);
        graphic.drawString(shooting, startPosition + 20, gameStartHeight + titleSize*7 + 10);
        
        graphic.setFont(new Font("Comic Sans MS", Font.BOLD, subTitleSize));
        graphic.setColor(Color.RED);
        String turnOffUnikey = "* Turn off Unikey and use ENG Keyboard before playing ! *";
        width = graphic.getFontMetrics().stringWidth(turnOffUnikey);
        graphic.drawString(turnOffUnikey, startPosition + GAME_WIDTH/2 - width/2, gameStartHeight + titleSize*9 + 10);
        
        //Key
        graphic.setFont(new Font("Comic Sans MS", Font.BOLD, titleSize));
        if(player == 1){
            graphic.setColor(Color.RED);
        }
        if(player == 2){
            graphic.setColor(lightBlue);
        }
        
        //Di chuyển trái
        graphic.drawString(left, startPosition + 20 + leftWidth, gameStartHeight + titleSize*3 + 10);
        
        //Di chuyển phải
        graphic.drawString(right, startPosition + 20 + rightWidth, gameStartHeight + titleSize*5 + 10);
        
        //Bắn
        graphic.drawString(shoot, startPosition + 20 + shootWidth, gameStartHeight + titleSize*7 + 10);

    }
    
    private void readyKey(String teamRed, String teamBlue, boolean tutorial){
        
        graphic.setFont(new Font("Comic Sans MS", Font.PLAIN, titleSize));
        graphic.setColor(Color.GREEN);
        
        int startPositionRed = 20 + GAME_WIDTH/2;
        int startPositionBlue = WINDOW_WIDTH - 20 - GAME_WIDTH/2;
        int height;
        
        if(tutorial){
            height = gameStartHeight + titleSize*12 + 10;
        }
        else{
            height = gameCenterHeight - titleSize/2;
        }
        
        String readyRed = "Press " + teamRed + " for READY !";
        width = graphic.getFontMetrics().stringWidth(readyRed);
        graphic.drawString(readyRed, startPositionRed - width/2, height); 
        
        String readyBlue = "Press " + teamBlue + " for READY !";
        width = graphic.getFontMetrics().stringWidth(readyBlue);
        graphic.drawString(readyBlue, startPositionBlue - width/2, height); 
    }
           
}
