package Assest;

import Config.FontColor;
import Config.Setting;
import Config.checkStats;

import java.awt.*;
import java.awt.event.KeyEvent;


public class KeyPress extends checkStats implements FontColor, Setting{
    
    private Graphics2D graphic;

    
    private boolean redLeftPress = false;
    private boolean redRightPress = false;
    private boolean redShootPress = false;
    
    private boolean blueLeftPress = false;
    private boolean blueRightPress = false;
    private boolean blueShootPress = false;
    
    private static final String  moveLeft = " Left";
    private static final String moveRight = "Right";
    private static final String      shot = "Shoot";
   
    private int width;
    
    
    public KeyPress(){
        
    }
    
    public void setGraphic(Graphics2D graphic){
        this.graphic = graphic;
                
        graphic.setColor(Color.WHITE);
        
        Stroke stroke = new BasicStroke(2f);
        graphic.setStroke(stroke);
        
        graphic.setFont(new Font("Comic Sans MS",Font.BOLD,keySize));
        width = graphic.getFontMetrics().stringWidth(shot);
        
        graphic.setFont(new Font("Comic Sans MS",Font.PLAIN,keySize));
        regconizeKey(1);
        regconizeKey(2);
      
    }
    
    //Nhấn phím
    public void keyPressed(KeyEvent e) {
        
        int key = e.getKeyCode();
        
        switch (key) {
            
            //Phím đội đỏ
            case redLeft -> redLeftPress = true;
                
            case redRight -> redRightPress = true;
                
            case redShoot -> redShootPress = true;
               
            
            //Phím đội xanh
            case blueLeft -> blueLeftPress = true;
                
            case blueRight -> blueRightPress = true;
                
            case blueShoot -> blueShootPress = true;
        }
    }
    
    //Thả phím
    public void keyReleased(KeyEvent e){

        
        int key = e.getKeyCode();

                
        switch (key) {
            //Phím đội đỏ
            case redLeft -> redLeftPress = false;
                
            case redRight -> redRightPress = false;
                
            case redShoot -> redShootPress = false;
              
            
            //Phím đội xanh
            case blueLeft -> blueLeftPress = false;
                
            case blueRight -> blueRightPress = false;
                
            case blueShoot -> blueShootPress = false;
        }
    }
    
    
    //Phát hiện phím
    private void regconizeKey(int type){
        
        int startPositionRightOutline;
        boolean left, right, shoot;
        
        switch(type){
            case 1 -> {
                startPositionRightOutline = centerPositionRedTeam - width/2 - 10;
                left = redLeftPress;
                right = redRightPress;
                shoot = redShootPress;
            }
            
            default -> {
                startPositionRightOutline = centerPositionBlueTeam - width/2 - 10;
                left = blueLeftPress;
                right = blueRightPress;
                shoot = blueShootPress;
            }
        }
        
        int startPositionLeftOutline = startPositionRightOutline - (width + 30);
        int startPositionShootOutline = startPositionRightOutline + (width + 30);

        
        //Qua trái
        if(right){
           
            switch (type) {
                case 1 -> graphic.setColor(lightRed);
                case 2 -> graphic.setColor(lightBlue);
            }
            
            graphic.fillRect(startPositionRightOutline, gameBottomHeight - keySize - 15, width + 20, 15 + keySize);
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,keySize));
            graphic.setColor(Color.WHITE);
            graphic.drawString(moveRight, startPositionRightOutline + 10, gameBottomHeight - 12);
        }
        
        else{
            graphic.setColor(Color.WHITE);
            graphic.setFont(new Font("Comic Sans MS",Font.PLAIN,keySize));
            graphic.drawString(moveRight, startPositionRightOutline + 10, gameBottomHeight - 12);
            graphic.drawRect(startPositionRightOutline, gameBottomHeight - keySize - 15, width + 20, 15 + keySize);
        }
        
        
        //Qua phải
        if(left){
            switch (type) {
                case 1 -> graphic.setColor(lightRed);
                case 2 -> graphic.setColor(lightBlue);
            }
            
            graphic.fillRect(startPositionLeftOutline, gameBottomHeight - keySize - 15, width + 20, 15 + keySize);
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,keySize));
            graphic.setColor(Color.WHITE);
            graphic.drawString(moveLeft, startPositionLeftOutline + 10, gameBottomHeight - 12);
        }
        else{
            graphic.setColor(Color.WHITE);
            graphic.setFont(new Font("Comic Sans MS",Font.PLAIN,keySize));
            graphic.drawString(moveLeft, startPositionLeftOutline + 10, gameBottomHeight - 12);
            graphic.drawRect(startPositionLeftOutline, gameBottomHeight - keySize - 15, width + 20, 15 + keySize);
        }
        
        
        //
        if(shoot){
       
            switch (type) {
                case 1 -> graphic.setColor(lightRed);
                case 2 -> graphic.setColor(lightBlue);
            }
            
            graphic.fillRect(startPositionShootOutline, gameBottomHeight - keySize - 15, width + 20, 15 + keySize);
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,keySize));
            graphic.setColor(Color.WHITE);
            graphic.drawString(shot, startPositionShootOutline + 10, gameBottomHeight - 12);
        }
        else{
            graphic.setColor(Color.WHITE);
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,keySize));
            graphic.drawString(shot, startPositionShootOutline + 10, gameBottomHeight - 12);
            graphic.drawRect(startPositionShootOutline, gameBottomHeight - keySize - 15, width + 20, 15 + keySize);
        }
    }
}
