package Assest;

import Config.checkStats;
import Config.FontColor;
import Config.Setting;

import java.awt.*;


public class Notification extends checkStats implements FontColor,Setting{
    
    private String victory, defeat, drawn;
    private int victoryWidth, defeatWidth, drawnWidth;
    
    public void ThongBao(Graphics g, String text,int type) {
       

        var small = new Font("Helvetica", Font.BOLD, Notifysize);
        g.setFont(small);
        int width = g.getFontMetrics().stringWidth(text);
        
        switch (type) {
            case 1:
            //Hình chữ nhật màu xanh
            g.setColor(new Color(0,32,48));
        
            //g.fillRect(Điểm chiều dài bắt dầu (x) ,y,Chiều dài hình chữ nhật, Chiều rộng hình chữ nhật)
            g.fillRect(40,gameCenterHeight - (Notifysize + Notifysize/2) , GAME_WIDTH - 40 , Notifysize + Notifysize/2);
        
            //Viền trắng
            g.setColor(Color.white);
            g.drawRect(30,gameCenterHeight - (int)(Notifysize*1.75), GAME_WIDTH - 20 , Notifysize*2);

            //Hiện chữ
            g.setColor(Color.white);
            g.drawString(text, centerPositionRedTeam - width/2 ,gameCenterHeight - Notifysize/2);
                break;
            
            case 2 :
            //Hình chữ nhật màu xanh
            g.setColor(new Color(0,32,48));
        
            //g.fillRect(Điểm chiều dài bắt dầu (x) ,y,Chiều dài hình chữ nhật, Chiều rộng hình chữ nhật)
            g.fillRect(WINDOW_WIDTH - GAME_WIDTH, gameCenterHeight - (Notifysize + Notifysize/2) , GAME_WIDTH - 40 , Notifysize + Notifysize/2);
        
            //Viền trắng
            g.setColor(Color.white);
            g.drawRect(startPositionBlueTeam + 10, gameCenterHeight - (int)(Notifysize*1.75), GAME_WIDTH - 20 , Notifysize*2);

            //Hiện chữ
            g.setColor(Color.white);
            g.drawString(text, centerPositionBlueTeam - width/2 , gameCenterHeight - Notifysize/2);
                break;
        }
        
  
    }
    
    public void ThongBaoNguoiThang(Graphics g, int red, int blue, boolean resetAll) {
        g.setFont(new Font("Helvetica", Font.BOLD, Notifysize));
        
        victory = "VICTORY";
        defeat = "DEFEAT";
        drawn = "DRAW - REMATCH";
        
        
        victoryWidth = g.getFontMetrics().stringWidth(victory);
        defeatWidth = g.getFontMetrics().stringWidth(defeat);
        drawnWidth = g.getFontMetrics().stringWidth(drawn);

            if(red > blue){
                redWin(g);
            }
            if(red < blue){
                blueWin(g);
            }
            if(red == blue){
                draw(g);
            }

            g.setFont(new Font("Helvetica", Font.BOLD, pressKeySize));
            String pressKey = "";
            int pressKeyWidth = 0;
            
            if(!resetAll){
                pressKey = String.format("PRESS %1s TO BEGIN THE NEXT MATCH !", keyStartRound);
                pressKeyWidth = g.getFontMetrics().stringWidth(pressKey);
            }
            else{
                pressKey = String.format("PRESS %1s TO RESTART !", keyResetAll);
                pressKeyWidth = g.getFontMetrics().stringWidth(pressKey);
            }
            
            g.setColor(Color.GREEN);
            g.drawString(pressKey, centerPositionRedTeam - pressKeyWidth/2 ,  gameCenterHeight + (int)(Notifysize));
            g.drawString(pressKey, centerPositionBlueTeam - pressKeyWidth/2 , gameCenterHeight + (int)(Notifysize));
            
            
    }
    
    private void redWin(Graphics g){
        //Viền trắng - Đội đỏ
        g.setColor(golden);
        g.drawRect(30,gameCenterHeight - (int)(Notifysize*1.75), GAME_WIDTH - 20 , Notifysize*2);

        //Hình chữ nhật - Team đỏ
        g.setColor(lightRed);
        
        //g.fillRect(Điểm chiều dài bắt dầu (x) ,y,Chiều dài hình chữ nhật, Chiều rộng hình chữ nhật)
        g.fillRect(40,gameCenterHeight - (Notifysize + Notifysize/2) , GAME_WIDTH - 40 , Notifysize + Notifysize/2);
        

        //Hiện chữ - Team đỏ
        g.setColor(golden);
        g.drawString(victory, centerPositionRedTeam - victoryWidth/2 ,gameCenterHeight - Notifysize/2);
           
        
        
        //Viền trắng - Ðội xanh
        g.setColor(silver);
        g.drawRect(WINDOW_WIDTH - GAME_WIDTH - 10,gameCenterHeight - (int)(Notifysize*1.75), GAME_WIDTH - 20 , Notifysize*2);

        //Hình chữ nhật - Team xanh
        g.setColor(lightPurple);
        //g.fillRect(Điểm chiều dài bắt dầu (x) ,y,Chiều dài hình chữ nhật, Chiều rộng hình chữ nhật)
        g.fillRect(WINDOW_WIDTH - GAME_WIDTH, gameCenterHeight - (Notifysize + Notifysize/2) , GAME_WIDTH - 40 , Notifysize + Notifysize/2);

        //Hiện chữ
        g.setColor(Color.WHITE);
        g.drawString(defeat, centerPositionBlueTeam - defeatWidth/2 ,gameCenterHeight - Notifysize/2);
    }
    
    private void blueWin(Graphics g){
        //Viền ngoài - Đội đỏ
        g.setColor(silver);
        g.drawRect(30,gameCenterHeight - (int)(Notifysize*1.75), GAME_WIDTH - 20 , Notifysize*2);

        //Hình chữ nhật - Team đỏ
        g.setColor(lightPurple);
        
        //g.fillRect(Điểm chiều dài bắt dầu (x) ,y,Chiều dài hình chữ nhật, Chiều rộng hình chữ nhật)
        g.fillRect(40,gameCenterHeight - (Notifysize + Notifysize/2) , GAME_WIDTH - 40 , Notifysize + Notifysize/2);
        

        //Hiện chữ - Team đỏ
        g.setColor(Color.WHITE);
        g.drawString(defeat, centerPositionRedTeam - defeatWidth/2 ,gameCenterHeight - Notifysize/2);
            
        
        //Viền ngoài - Ðội xanh
        g.setColor(golden);
        g.drawRect(WINDOW_WIDTH - GAME_WIDTH - 10,gameCenterHeight - (int)(Notifysize*1.75), GAME_WIDTH - 20 , Notifysize*2);
        
        //Hình chữ nhật - Team xanh
        g.setColor(lightRed);
        
        //g.fillRect(Điểm chiều dài bắt dầu (x) ,y,Chiều dài hình chữ nhật, Chiều rộng hình chữ nhật)
        g.fillRect(WINDOW_WIDTH - GAME_WIDTH,gameCenterHeight - (Notifysize + Notifysize/2) , GAME_WIDTH - 40 , Notifysize + Notifysize/2);

        //Hiện chữ - Team xanh
        g.setColor(golden);
        g.drawString(victory, centerPositionBlueTeam - victoryWidth/2 ,gameCenterHeight - Notifysize/2);
    }
    
    private void draw(Graphics g){
        //Viền trắng - Đội đỏ
        g.setColor(Color.WHITE);
        g.drawRect(30,gameCenterHeight - (int)(Notifysize*1.75), GAME_WIDTH - 20 , Notifysize*2);
       
        
        //Hình chữ nhật - Team đỏ
        g.setColor(new Color(0,32,48));
        
        //g.fillRect(Điểm chiều dài bắt dầu (x) ,y,Chiều dài hình chữ nhật, Chiều rộng hình chữ nhật)
        g.fillRect(40,gameCenterHeight - (Notifysize + Notifysize/2) , GAME_WIDTH - 40 , Notifysize + Notifysize/2);
        

        //Hiện chữ - Team đỏ
        g.setColor(Color.WHITE);
        g.drawString(drawn, centerPositionRedTeam - drawnWidth/2 ,gameCenterHeight - Notifysize/2);
            
        
        
        //Hình chữ nhật - Team xanh
        g.setColor(new Color(0,32,48));
        //g.fillRect(Điểm chiều dài bắt dầu (x) ,y,Chiều dài hình chữ nhật, Chiều rộng hình chữ nhật)
        g.fillRect(WINDOW_WIDTH - GAME_WIDTH,gameCenterHeight - (Notifysize + Notifysize/2) , GAME_WIDTH - 40 , Notifysize + Notifysize/2);

        //Hiện chữ
        g.setColor(Color.white);
        g.drawString(drawn, centerPositionBlueTeam - drawnWidth/2 ,gameCenterHeight - Notifysize/2);
        
        //Viền trắng - Ðội xanh
        g.setColor(Color.WHITE);
        g.drawRect(WINDOW_WIDTH - GAME_WIDTH - 10,gameCenterHeight - (int)(Notifysize*1.75), GAME_WIDTH - 20 , Notifysize*2);

    }
}
