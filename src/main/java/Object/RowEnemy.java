package Object;

import Config.Resources;
import Config.Setting;

import javax.swing.*;

public class RowEnemy extends Sprite implements Resources,Setting{
    private int totalEnemyPerRow, totalLength;
    

    //Constructor
    public RowEnemy(int x, int y, int totalWidth, int direction) {
        this.totalEnemyPerRow = ALIEN_PER_ROW;
        initRowAlien(x, y,totalWidth, direction);
    }
    
    
    //Khởi tạo
    private void initRowAlien(int xStart, int yStart, int totalWidth, int direction) {
        this.x = xStart;
        this.y = yStart;
        this.totalLength = totalWidth;
        this.direction = direction;
        
        var rowImage = new ImageIcon(getClass().getResource(rowEnemyTestImage));
        setImage(rowImage.getImage());
    }

    
    //Di chuyển
    public void move(int direction) {
        this.totalLength += direction;
        this.x += direction;
    }
    
    
    //Loại bỏ hàng
    public void enemyKill(){
        this.totalEnemyPerRow --;
    }

    //Kẻ địch còn lại trên 1 hàng
    public int getTotalEnemyPerRow(){
        return totalEnemyPerRow;
    }
    
    
    //Tổng chiều dài
    public int getTotalLength(){
        return totalLength;
    }
    
    public void setTotalLength(int totalLength){
        this.totalLength = totalLength;
    }
}
