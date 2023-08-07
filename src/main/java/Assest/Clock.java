package Assest;

import Config.FontColor;
import Config.checkStats;
import Config.Setting;

import java.awt.*;

public class Clock extends checkStats implements FontColor, Setting{
    private int type, time, timeLeftWidth, overTimeWidth, width, widthWarning;
    private String timeString, timeLeft, overTime, warning;
    private boolean Overtime;
    private Graphics graphic;
    

    
    public Clock(int type){
        this.type = type;
        this.time = time;
    }
    

    
    public void drawTime(Graphics graphic, int time, boolean Overtime, boolean running){
        this.time = time;
        this.Overtime = Overtime;
        this.graphic = graphic;
        
        graphic.setColor(Color.white);
	graphic.setFont(new Font("Segoe Print",Font.PLAIN,size));
        
        timeLeft = "Time left: ";
        timeLeftWidth = graphic.getFontMetrics().stringWidth(timeLeft);
        
        graphic.setFont(new Font("Segoe Print",Font.BOLD,size));
        overTime = "Overtime: ";
        overTimeWidth = graphic.getFontMetrics().stringWidth(overTime);
        
        //Vẽ đường: drawLine(x1,y1,x2,y2) [x1,y1]: Tọa độ bắt đầu, [x2,y2]: Tọa độ thứ 2
        //g.drawLine(WINDOW_WIDTH/2, 0, WINDOW_WIDTH/2, WINDOW_HEIGHT);	
        int minute = time/60;
        int second = time - (minute*60);
        
        graphic.setFont(new Font("Segoe Print",Font.BOLD,timeSize));
        timeString = String.format("%1d:%02d", minute,second);        
        
        //Tính độ dài chữ
        width = graphic.getFontMetrics().stringWidth(timeString);

        
        switch (type) {
            case 1 -> {
                if(running){
                    redWarning();
                }

                redTime();
            }
                
            case 2 -> {
                if(running){
                    blueWarning(); 
                }

                blueTime();
            }
        }
  
    }
    
    private void redTime(){
          if(!Overtime){
                    //Chữ "Time left: "
                    graphic.setFont(new Font("Segoe Print",Font.PLAIN,size));
                    graphic.setColor(Color.WHITE);
                    graphic.drawString(timeLeft, endPositionRedTeam - width - timeLeftWidth, gameStartHeight - 10);
                }
                else{
                    //Chữ "Overtime: "
                    graphic.setFont(new Font("Segoe Print",Font.BOLD,size));
                    graphic.setColor(new Color(191,143,0));
                    graphic.drawString(overTime, endPositionRedTeam - width - overTimeWidth, gameStartHeight - 10);
                }
                
                //Thời gian
                graphic.setFont(new Font("Segoe Print",Font.BOLD,timeSize)); 
                if(time <= 30 && time % 2 == 0){
                    graphic.setColor(Color.RED);
                }
                else{
                    graphic.setColor(Color.WHITE);
                }
                graphic.drawString(timeString, endPositionRedTeam - width, gameStartHeight - 10);
    }
    
    private void blueTime(){
        if(!Overtime){
            //Chữ "Time left: "
            graphic.setFont(new Font("Segoe Print",Font.PLAIN,size));
            graphic.setColor(Color.WHITE);
            graphic.drawString(timeLeft, endPositionBlueTeam - width - timeLeftWidth, gameStartHeight - 10);
        }
        
        else{
            //Chữ "Overtime: "
            graphic.setFont(new Font("Segoe Print",Font.BOLD,size));
            graphic.setColor(new Color(191,143,0));
            graphic.drawString(overTime, endPositionBlueTeam - width - timeLeftWidth, gameStartHeight - 10);
        }
          
        //Thời gian
        graphic.setFont(new Font("Segoe Print",Font.BOLD,timeSize)); 
        if(time <= 30 && time % 2 == 0){
            graphic.setColor(Color.RED);
        }
        
        else{
            graphic.setColor(Color.WHITE);
        }
        graphic.drawString(timeString, endPositionBlueTeam - width, gameStartHeight - 10);
                    
    }
    
    private void redWarning(){
        if((Overtime && 60 <= OVERTIME - NOTIFICATION_DURATION*2 && time <= 60 && time >= 60 - NOTIFICATION_DURATION) || (!Overtime && 60 < TIME && time <= 60 && time >= 60 - NOTIFICATION_DURATION) ){
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,warningSize)); 
            warning = " Seconds Left";
            widthWarning = graphic.getFontMetrics().stringWidth(warning);
            
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,timeSize)); 
            String timeString = "60";
            int widthTime = graphic.getFontMetrics().stringWidth(timeString);
            graphic.setColor(Color.GREEN);
            

            redWarningTimeLeft(widthTime, timeString);
        }
        
        if((Overtime && 30 <= OVERTIME - NOTIFICATION_DURATION*2 && time <= 30 && time >= 30 - NOTIFICATION_DURATION) || (!Overtime && time <= 30 && time >= 30 - NOTIFICATION_DURATION && 30 < TIME) ){
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,warningSize)); 
            warning = " Seconds Left";
            widthWarning = graphic.getFontMetrics().stringWidth(warning);
            
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,timeSize)); 
            String time = "30";
            int widthTime = graphic.getFontMetrics().stringWidth(time);
            graphic.setColor(new Color(191,143,0));
            
            redWarningTimeLeft(widthTime, time);
        }
        
        if((Overtime && time <= OVERTIME - NOTIFICATION_DURATION*2 && time <= 10 && time > 0) || (!Overtime && time <= 10 && time > 0 && time != TIME)){
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,timeSize)); 
            String timeString = String.format("%02d", time);
            int widthTime = graphic.getFontMetrics().stringWidth(timeString);
            
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,warningSize)); 
            warning = "Battle ends in: ";
            widthWarning = graphic.getFontMetrics().stringWidth(warning);
            graphic.setColor(new Color(191,143,0));
            
            graphic.drawString(warning, centerPositionRedTeam - (widthWarning + widthTime)/2, gameStartHeight + timeSize + 5);
        
        
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,timeSize)); 
            graphic.setColor(new Color(192,0,0));
            graphic.drawString(timeString, centerPositionRedTeam - (widthWarning + widthTime)/2 + widthWarning, gameStartHeight + warningSize + 10);
        }
        
        if(Overtime && time <= OVERTIME && time > OVERTIME - NOTIFICATION_DURATION){

            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,warningSize)); 
            String subWarning = " - You have 1 Life Left -";
            int widthsubWaring = graphic.getFontMetrics().stringWidth(subWarning);
            graphic.setColor(new Color(191,143,0));
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,timeSize)); 
            warning = "SUDDEN DEATH";
            widthWarning = graphic.getFontMetrics().stringWidth(warning);
            graphic.setColor(new Color(192,0,0));
            
            graphic.drawString(warning, centerPositionRedTeam - (widthWarning + widthsubWaring)/2, gameStartHeight + timeSize + 5);
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,warningSize));
            graphic.setColor(Color.WHITE);
            graphic.drawString(subWarning, centerPositionRedTeam - (widthWarning + widthsubWaring)/2 + widthWarning, gameStartHeight + timeSize + 5);
        }
        
        if(Overtime && time <= OVERTIME - NOTIFICATION_DURATION && time > OVERTIME - NOTIFICATION_DURATION*2){

            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,warningSize)); 
            String subWarning = " Extra Time";
            int widthsubWaring = graphic.getFontMetrics().stringWidth(subWarning);
            graphic.setColor(new Color(191,143,0));
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,timeSize)); 
            warning = String.format("+%1ds", OVERTIME);
            widthWarning = graphic.getFontMetrics().stringWidth(warning);
            graphic.setColor(new Color(192,0,0));
            
            graphic.drawString(warning, centerPositionRedTeam - (widthWarning + widthsubWaring)/2, gameStartHeight + timeSize + 5);
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,warningSize));
            graphic.setColor(Color.WHITE);
            graphic.drawString(subWarning, centerPositionRedTeam - (widthWarning + widthsubWaring)/2 + widthWarning, gameStartHeight + timeSize + 5);
        }

    }
    
    private void redWarningTimeLeft(int widthTime, String time){
        graphic.drawString(time, centerPositionRedTeam - (widthWarning + widthTime)/2, gameStartHeight + timeSize + 5);
        
        
        graphic.setFont(new Font("Comic Sans MS",Font.BOLD,warningSize)); 
        graphic.setColor(Color.WHITE);
        graphic.drawString(warning, centerPositionRedTeam - (widthWarning + widthTime)/2 + widthTime, gameStartHeight + warningSize + 10);
    }
    
    private void blueWarning(){
        if((Overtime && 60 <= OVERTIME - NOTIFICATION_DURATION*2 && time <= 60 && time >= 60 - NOTIFICATION_DURATION) || (!Overtime && time <= 60 && time >= 60 - NOTIFICATION_DURATION && 60 < TIME) ){
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,warningSize)); 
            warning = " Seconds Left";
            widthWarning = graphic.getFontMetrics().stringWidth(warning);
            
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,timeSize)); 
            String timeString = "60";
            int widthTime = graphic.getFontMetrics().stringWidth(timeString);
            graphic.setColor(Color.GREEN);
            

            blueWarningTimeLeft(widthTime, timeString);
        }
        
        if((Overtime && 30 <= OVERTIME - NOTIFICATION_DURATION*2 && time <= 30 && time >= 30 - NOTIFICATION_DURATION) || (!Overtime && time <= 30 && time >= 30 - NOTIFICATION_DURATION && 30 < TIME) ){
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,warningSize)); 
            warning = " Seconds Left";
            widthWarning = graphic.getFontMetrics().stringWidth(warning);
            
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,timeSize)); 
            String time = "30";
            int widthTime = graphic.getFontMetrics().stringWidth(time);
            graphic.setColor(new Color(191,143,0));
            
            blueWarningTimeLeft(widthTime, time);
        }
        
        if((Overtime && time <= OVERTIME - NOTIFICATION_DURATION*2 && time <= 10 && time > 0) || (!Overtime && time <= 10 && time > 0  && time != TIME)){
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,timeSize)); 
            String timeString = String.format("%02d", time);
            int widthTime = graphic.getFontMetrics().stringWidth(timeString);
            
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,warningSize)); 
            warning = "Battle ends in: ";
            widthWarning = graphic.getFontMetrics().stringWidth(warning);
            graphic.setColor(new Color(191,143,0));
            
            graphic.drawString(warning, centerPositionBlueTeam - (widthWarning + widthTime)/2, gameStartHeight + timeSize + 5);
        
        
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,timeSize)); 
            graphic.setColor(new Color(192,0,0));
            graphic.drawString(timeString, centerPositionBlueTeam - (widthWarning + widthTime)/2 + widthWarning, gameStartHeight + warningSize + 10);
        }
        
        if(Overtime && time <= OVERTIME && time > OVERTIME - NOTIFICATION_DURATION){

            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,warningSize)); 
            String subWarning = " - You have 1 Life Left -";
            int widthsubWaring = graphic.getFontMetrics().stringWidth(subWarning);
            graphic.setColor(new Color(191,143,0));
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,timeSize)); 
            warning = "SUDDEN DEATH";
            widthWarning = graphic.getFontMetrics().stringWidth(warning);
            graphic.setColor(new Color(192,0,0));
            
            graphic.drawString(warning, centerPositionBlueTeam - (widthWarning + widthsubWaring)/2, gameStartHeight + timeSize + 5);
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,warningSize));
            graphic.setColor(Color.WHITE);
            graphic.drawString(subWarning, centerPositionBlueTeam - (widthWarning + widthsubWaring)/2 + widthWarning, gameStartHeight + timeSize + 5);
        }
        
        if(Overtime && time <= OVERTIME - NOTIFICATION_DURATION && time > OVERTIME - NOTIFICATION_DURATION*2){

            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,warningSize)); 
            String subWarning = " Extra Time";
            int widthsubWaring = graphic.getFontMetrics().stringWidth(subWarning);
            graphic.setColor(new Color(191,143,0));
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,timeSize)); 
            warning = String.format("+%1ds", OVERTIME);
            widthWarning = graphic.getFontMetrics().stringWidth(warning);
            graphic.setColor(new Color(192,0,0));
            
            graphic.drawString(warning, centerPositionBlueTeam - (widthWarning + widthsubWaring)/2, gameStartHeight + timeSize + 5);
            
            graphic.setFont(new Font("Comic Sans MS",Font.BOLD,warningSize));
            graphic.setColor(Color.WHITE);
            graphic.drawString(subWarning, centerPositionBlueTeam - (widthWarning + widthsubWaring)/2 + widthWarning, gameStartHeight + timeSize + 5);
        }

    }
    
    private void blueWarningTimeLeft(int widthTime, String time){
        graphic.drawString(time, centerPositionBlueTeam - (widthWarning + widthTime)/2, gameStartHeight + timeSize + 5);
        
        
        graphic.setFont(new Font("Comic Sans MS",Font.BOLD,warningSize)); 
        graphic.setColor(Color.WHITE);
        graphic.drawString(warning, centerPositionBlueTeam - (widthWarning + widthTime)/2 + widthTime , gameStartHeight + warningSize + 10);
    }
}
