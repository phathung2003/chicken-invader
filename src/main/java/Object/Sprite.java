package Object;

import java.awt.Image;

public class Sprite{

    private boolean visible;
    private Image image;
    private boolean dying;
    int x,y, direction, dx;

    //Constructor
    public Sprite() {

        visible = true;
    }
    
    
    //Hiển thị
    public boolean isVisible() {

        return visible;
    }

    public void setVisible(boolean visible) {

        this.visible = visible;
    }

    
    //Lấy hình ảnh
    public Image getImage() {

        return image;
    }
    
    public void setImage(Image image) {

        this.image = image;
    }

   
    
    //Tọa độ X
    public int getX() {

        return x;
    }
     
    public void setX(int x) {

        this.x = x;
    }

    
    //Tọa độ Y
    public int getY() {

        return y;
    }
    
    public void setY(int y) {

        this.y = y;
    }

    
    //Chiều di chuyển
    public int getDirection(){
        return direction;
    }
    
    public void setDirection(int direction) {

        this.direction = direction;
    }
    

    //Chết
    public boolean isDying() {
        return this.dying;
    }
    
    public void die() {

        visible = false;
    }
        
    public void setDying(boolean dying) {
        this.dying = dying;
    }
}
