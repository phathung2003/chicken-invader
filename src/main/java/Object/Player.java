package Object;

import Config.Resources;
import Config.Setting;
import Config.checkStats;

import javax.swing.*;
import java.awt.event.*;

public class Player extends Sprite implements Setting, Resources{

    private int type;
    private int life;
    
    //Constructor
    public Player(int type) {
        this.type = type;
        this.life = Setting.LIFE;
        
        initPlayer();
    }
    
    //Khởi tạo người chơi
    public void initPlayer() {

        var player = new ImageIcon(getClass().getResource(playerImage));

        setImage(player.getImage());

        int START_X;
        int START_Y;
        
        //Vị trí X bắt đầu
        switch (type) {
            
            //Đội đỏ
            case 1 -> {
                START_X = WINDOW_WIDTH/2 - 20 - GAME_WIDTH/2 - PLAYER_WIDTH/2;
                setX(START_X);
            }
            
            //Đội xanh
            case 2 -> {
                START_X = WINDOW_WIDTH - 20 - GAME_WIDTH/2 - PLAYER_WIDTH/2;
                setX(START_X);
            }
        }
        
        //Vị trí Y bắt đầu
        START_Y = checkStats.groundHeigth - PLAYER_HEIGHT - 5;
        setY(START_Y);
    }

    //Mất mạng
    public void death(){
       this.life--; 
    }
    
    //Overtime
    public void suddenDeath(){
       this.life = 1;
    }
    
    //Xem số mạng
    public int life(){
        return life;
    }
    
    //Di chuyển
    public void move(){
        x += dx;

        //Xuyên tường
        switch (type) {
            
            //Ðội đỏ
            case 1 -> {
                
                //Đụng tường phải
                if (x > GAME_WIDTH + 17 - PLAYER_WIDTH) {
                    x = 23;
                }
                
                //Đụng tường trái
                if (x < 23) {
                    x = GAME_WIDTH + 17 - PLAYER_WIDTH;
                }
            }
            
            //Đội xanh
            case 2 -> {
                
                //Đụng tường phải
                if (x > WINDOW_WIDTH - 23 - PLAYER_WIDTH) {
                    x = WINDOW_WIDTH - GAME_WIDTH - PLAYER_WIDTH;
                }
                
                //Đụng tường 
                if (x < WINDOW_WIDTH - GAME_WIDTH - PLAYER_WIDTH) {
                    x = WINDOW_WIDTH - 23 - PLAYER_WIDTH;
                }
            }
        }
       
    }

    //Giữ phím - Tăng tọa độ di chuyển
    public void keyPressed(KeyEvent e, int speedIncrease) {

        int key = e.getKeyCode();

        switch (type) {
            
            //Đội đỏ
            case 1 -> {
                
                //Qua trái
                if (key == redLeft) {
                    dx = -1 * speedIncrease;
                }

                //Qua phải
                if (key == redRight) {
                    dx = speedIncrease;
                }
            }
            
            //Đội xanh
            case 2 -> {
                //Qua trái
                if (key == blueLeft) {
                    dx = -1 * speedIncrease;
                }

                //Qua phải
                if (key == blueRight) {
                    dx = speedIncrease;
                }
            }
        }
        
    }
    
    
    //Thả phím - Đứng yên
    public void keyReleased(KeyEvent e){

        int key = e.getKeyCode();
            switch (type) {
                
            //Đội đỏ
            case 1 -> {
                if (key == redLeft || key == redRight) {
                    dx = 0;
                }
            }
            
            
            //Đội xanh
            case 2 -> {
                if (key == blueLeft || key == blueRight){
                    dx = 0;
                }
            }
        }
    }
}
