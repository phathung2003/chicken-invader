package Assest;

import Config.checkStats;
import Config.FontColor;
import Config.Setting;

import java.awt.*;


public class BattleFiled extends checkStats implements FontColor, Setting{

    private int width;
    
    public void drawBattleFiled(Graphics2D graphic) {
		        
        //Lệnh làm đậm viền ( Nhớ dùng Graphics2D ! )
        Stroke stroke = new BasicStroke(2f);
        graphic.setStroke(stroke);
        
        graphic.setColor(Color.GREEN);
        
        //Đường màu xanh - Đội đỏ
        //drawLine(x1,y1,x2,y2) ứng với Tọa độ bắt đầu[x1,y1] và tọa độ kết thúc[x2,y2] 
        graphic.drawLine(startPositionRedTeam, groundHeigth , endPositionRedTeam, groundHeigth);        
        
        
        //Đường màu xanh - Đội xanh
        graphic.drawLine(startPositionBlueTeam,groundHeigth ,endPositionBlueTeam, groundHeigth);        

        
        
        //Đội đỏ
        stroke = new BasicStroke(3f);
        graphic.setStroke(stroke);
        graphic.setColor(Color.RED);
  
        
        //Lệnh bo tròn
        graphic.drawRoundRect(startPositionRedTeam,gameStartHeight, GAME_WIDTH, GAME_HEIGHT,10,10);
        


        
        //Đội xanh
        graphic.setColor(Color.BLUE);
        graphic.setStroke(stroke);
	
        //Lệnh bo tròn
        graphic.drawRoundRect(startPositionBlueTeam,gameStartHeight, GAME_WIDTH, GAME_HEIGHT,10,10);
    }
    
    public void redReady(boolean ready, Graphics g){
        g.setFont(new Font("Comic Sans MC",Font.BOLD,stateSize));
        g.setColor(Color.RED);
        
        String readyTrue = "Team Red Ready";
        String readyFalse = "Team Red Not Ready";
        
        if(ready){
            width = g.getFontMetrics().stringWidth(readyTrue);
            g.drawString(readyTrue,centerPositionRedTeam - width/2, gameBottomHeight + stateSize);
        }
        
        else{
            width = g.getFontMetrics().stringWidth(readyFalse);
            g.drawString(readyFalse,centerPositionRedTeam - width/2, gameBottomHeight + stateSize);
        }
    }
    
    public void blueReady(boolean ready, Graphics g){
        g.setFont(new Font("Comic Sans MC",Font.BOLD,stateSize));
        g.setColor(lightBlue);
        
        String readyTrue = "Team Blue Ready";
        String readyFalse = "Team Blue Not Ready";
        
        if(ready){
            width = g.getFontMetrics().stringWidth(readyTrue);
            g.drawString(readyTrue,centerPositionBlueTeam - width/2, gameBottomHeight + stateSize);
        }
        
        else{
            width = g.getFontMetrics().stringWidth(readyFalse);
            g.drawString(readyFalse,centerPositionBlueTeam  - width/2, gameBottomHeight + stateSize);
        }
    }
    
    
    public void countdownRed (Graphics g,int number){
        g.setFont(new Font("Comic Sans MC",Font.BOLD,countdownSize));

        String count = String.valueOf(number);

        if(number <= 0){
            count = "GO";
        }
        width = g.getFontMetrics().stringWidth(count);
        
        g.setColor(Color.RED);
        g.drawString(count,centerPositionRedTeam - width/2, gameCenterHeight + stateSize/2 );
    }
    
    public void countdownBlue (Graphics g,int number){
        g.setFont(new Font("Comic Sans MC",Font.BOLD,countdownSize));
        
        String count = String.valueOf(number);
        
        if(number <= 0){
            count = "GO";
        }
        width = g.getFontMetrics().stringWidth(count);
       
        g.setColor(lightBlue);
        g.drawString(count,centerPositionBlueTeam - width/2, gameCenterHeight + stateSize/2);
    }
}
