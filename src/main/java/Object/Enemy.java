package Object;

import Config.Resources;

import javax.swing.*;

public class Enemy extends Sprite implements Resources{
    private Bomb bomb;

    
    //Constructor
    public Enemy(int x, int y,int direction) {
        initEnemy(x, y, direction);
    }

    
    //Khởi tạo đối tượng
    private void initEnemy(int x, int y, int direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;

        bomb = new Bomb(x, y);

        var enemy = new ImageIcon(getClass().getResource(enemyImage));
        setImage(enemy.getImage());
    }

    
    //Di chuyển
    public void move(int direction) {
        this.x += direction;
    }

    
    //Lấy bomb
    public Bomb getBomb() {
        return bomb;
    }
}
