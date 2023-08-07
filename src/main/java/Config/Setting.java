package Config;

import java.awt.event.KeyEvent;

public interface Setting {

    //Tiêu đề
    String title = "Chicken Invader (Scuffed Edition)";
    String subTitle = "Final Product";
    
    //Tên người chơi
    String redName = "Player 1";
    String blueName = "Player 2";
    
    //Đấu Best Of
    int BO = 3;
    
    //Số mạng
    int LIFE = 3;
    
    //Thời gian hồi sinh
    int TIME_REVIVE = 5;
    
    //Thời gian đếm ngược
    int START_COUNTDOWN = 3;
    
    //Thời gian chơi
    int TIME = 90;
    //Quá giờ
    int OVERTIME = 90;
    
    //Level
    int START_LEVEL = 1;
    int SPEED = 10;
    
    //Enemy Setting
    int ALIEN_PER_ROW = 11;
    int ROWS = 3;
    double HE_SO_CACH = 2;
    double HE_SO_DONG = 1.7;
    int GO_DOWN = 5;
    int CHANCE = 5;

    //Score
    int ScoreDifferenceWeight = 20;

    
    //Modify
    boolean Showcase = false;
    boolean Hitbox = true;
    boolean TUTORIAL = true;

    //Phím điều khiển - Đội đỏ
    int redLeft = KeyEvent.VK_Z;
    String keyRedLeft = "Z";
    
    int redRight = KeyEvent.VK_C;
    String keyRedRight = "C";
    
    int redShoot = KeyEvent.VK_X;
    String keyRedShoot = "X";
    
    //Phím điều khiển - Đội xanh
    int blueLeft = KeyEvent.VK_LEFT;
    String keyBlueLeft = "LEFT";
    
    int blueRight = KeyEvent.VK_RIGHT;
    String keyBlueRight = "RIGHT";
    
    int blueShoot = KeyEvent.VK_DOWN;
    String keyBlueShoot = "DOWN";
    
    
    //Phím reset lại từ đầu
    int resetAll = KeyEvent.VK_SPACE;
    String keyResetAll = "SPACE";
    
    //Phím bắt đầu round mới
    int startRound = KeyEvent.VK_ENTER;
    String keyStartRound = "ENTER";
    

    //Hitbox
    int ALIEN_HEIGHT = 25;
    int ALIEN_WIDTH = 25;
    
    int PLAYER_WIDTH = 15;
    int PLAYER_HEIGHT = 10;
    
    int BULLET_WIDTH = 6;
    int BULLET_HEIGHT = 18;
    
    int BOMB_HEIGHT = 10;
    int BOMB_WIDTH = 10;
    
    //Thời gian Warning
    int NOTIFICATION_DURATION = 3;
    
    //Màn hình
    int WINDOW_WIDTH = 1360;
    int WINDOW_HEIGHT = 768;

    //Khu vực chơi
    int GAME_WIDTH = 640;
    int GAME_HEIGHT = 480;
    
    int BORDER_RIGHT = 30;
    int BORDER_LEFT = 5;

    int GROUND = 0;
}
