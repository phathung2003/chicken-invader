package Object;

import Config.Resources;
import Config.Setting;

import javax.swing.ImageIcon;

public class Shot extends Sprite implements Resources, Setting{
    
    //Constructor
    public Shot() {
    }
    public Shot(int x, int y) {

        initShot(x, y);
    }

    
    //Khởi tạo
    private void initShot(int x, int y) {
        
        var shot = new ImageIcon(getClass().getResource(shotImage));
        setImage(shot.getImage());

        
        //Cài đặt HitBox
        setX(x + BULLET_WIDTH);
        setY(y - BULLET_HEIGHT);
    }
}
