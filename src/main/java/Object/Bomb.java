package Object;

import Config.Resources;

import javax.swing.*;

public class Bomb extends Sprite implements Resources{

    //Tình trạng bị phá hủy
    private boolean destroyed;

    //Constructor
    public Bomb(int x, int y) {
        initBomb(x, y);
    }

    //Khởi tạo Bomb
    public void initBomb(int x, int y) {
        
        setDestroyed(true);
        
        //Cài đặt Hitbox
        this.x = x;
        this.y = y;
            
        var bomb = new ImageIcon(getClass().getResource(bombImage));
        setImage(bomb.getImage());
    }

    //Cài tình trạng
    public void setDestroyed(boolean destroyed) {
        this.destroyed = destroyed;
    }

    //Lấy tình trạng
    public boolean isDestroyed() {
        return destroyed;
    }
}
