package Assest;

import Config.FontColor;
import Config.checkStats;
import Config.Setting;

import java.awt.*;

public class Score extends checkStats implements FontColor, Setting{
    
    public int Point = 0;
    public int enemyShot = 0;
    private int level = START_LEVEL;
    
    private int round = 1;
    private int redMatch = 0;
    private int blueMatch = 0;
    private int width;
    
    private static boolean GAME = false;
    private String Life;
    

    
    public void draw(Graphics g, int type, int life) {

        //Vẽ đường: drawLine(x1,y1,x2,y2) [x1,y1]: Tọa độ bắt đầu, [x2,y2]: Tọa độ thứ 2
        //g.drawLine(WINDOW_WIDTH/2, 0, WINDOW_WIDTH/2, WINDOW_HEIGHT);
		
        String Score = String.format("Score: %d", Point);
        String Level = String.format("Level: %d", level);

        if(life > 1){
            Life = String.format("Lifes: %1d", life);
        }
        if(life == 1){
            Life = "Final Life";
        }
        if(life <= 0){
            Life = "Game Over";
        }


        switch (type) {
            case 1:
                g.setColor(Color.WHITE);
                g.setFont(new Font("Segoe Print",Font.PLAIN,sizeScore));
                g.drawString(Score,startPositionRedTeam, gameStartHeight - 10);

                g.setFont(new Font("Comic Sans MS",Font.PLAIN, levelSize));
                width = g.getFontMetrics().stringWidth(Level);
                g.drawString(Level, endPositionRedTeam - 5 - width, gameBottomHeight - levelSize/2);
                
                width = g.getFontMetrics().stringWidth(Life);
                
                if(life <= 1){
                    g.setColor(Color.RED);
                    g.setFont(new Font("Comic Sans MS",Font.BOLD,levelSize));
                }
                g.drawString(Life,startPositionRedTeam + 5, gameBottomHeight - levelSize/2);
                break;
                
            case 2:
                g.setColor(Color.WHITE);
                g.setFont(new Font("Segoe Print",Font.PLAIN,size));
                g.drawString(Score, startPositionBlueTeam ,gameStartHeight - 10);
                
                g.setFont(new Font("Comic Sans MS",Font.PLAIN,levelSize));
                width = g.getFontMetrics().stringWidth(Level);
                g.drawString(Level, endPositionBlueTeam - 5 - width, gameBottomHeight - levelSize/2);
                
                
                if(life <= 1){
                    g.setColor(Color.RED);
                    g.setFont(new Font("Comic Sans MS",Font.BOLD,levelSize));
                }
                g.drawString(Life, startPositionBlueTeam + 5, gameBottomHeight - levelSize/2);
                break;
        }   
    }
    
    public void resetEnemy(){
        this.enemyShot = 0;
        level++; 
    }
    
    public int getLevel(){
        return level;
    }
    
    public int getScore(){
        return Point;
    }
    
    public int getMatch(){
        return round;
    }
    
    public int getRedScore(){
        return redMatch;
    }
    
    public int getBlueScore(){
        return blueMatch;
    }
    
    public boolean getGAME(){
        return GAME;
    }
    //Thêm vòng mới
    public void newRound(){
        round++;
    }
        
    public void ranking(int red, int blue, Graphics graphic){
        String first = "1st";
        String second = "2nd";
        String draw = "Draw";
        
        graphic.setFont(new Font("Comic Sans MS",Font.BOLD, rankSize));
        
        int widthFirst = graphic.getFontMetrics().stringWidth(first);
        int widthSecond = graphic.getFontMetrics().stringWidth(second);
        int widthDraw = graphic.getFontMetrics().stringWidth(draw);
        
        if(red > blue){
            graphic.setColor( new Color(255, 215, 0));
            graphic.drawString(first, centerPositionRedTeam - widthFirst/2, gameStartHeight - 10);
             
            graphic.setColor( new Color(206, 201, 201));
            graphic.drawString(second, centerPositionBlueTeam - widthSecond/2  , gameStartHeight - 10);
        }
        
        if(blue > red){
            graphic.setColor( new Color(206, 201, 201));
            graphic.drawString(second, centerPositionRedTeam - widthSecond/2, gameStartHeight - 10);
             

            graphic.setColor( new Color(255, 215, 0));
            graphic.drawString(first, centerPositionBlueTeam - widthFirst/2  , gameStartHeight - 10);
        }
                
        if(blue == red){
            graphic.setColor(Color.GRAY);
            graphic.drawString(draw, centerPositionRedTeam - widthDraw/2, gameStartHeight - 10);
            graphic.drawString(draw, centerPositionBlueTeam - widthDraw/2  , gameStartHeight - 10);
        }
    }
    
    public void scoreDifference(int red, int blue, Graphics graphic, Graphics2D graphic2D){
        graphic.setFont(new Font("Segoe Print",Font.PLAIN, sizeDifference));
        graphic.setColor(Color.WHITE);
        String redDifference, blueDifference;
        
        String redScore = String.format("%1d", red);
        int redWidth = graphic.getFontMetrics().stringWidth(redScore);
        
        String blueScore = String.format("%1d", blue);
        int blueWidth = graphic.getFontMetrics().stringWidth(blueScore);
        
        if(red == blue){
            graphic.drawString(redScore, endPositionRedTeam - redWidth, gameBottomHeight + 20 + sizeDifference);
            graphic.drawString(blueScore, startPositionBlueTeam, gameStartHeight + GAME_HEIGHT + 20 + sizeDifference);
        }
        
        //Đội đỏ hơn điểm
        if(red > blue){
            redDifference =  "+" + (red - blue);
            blueDifference = String.format("%1d", blue - red);
            
            graphic.setColor(Color.GREEN);
            graphic.drawString(redDifference, startPositionRedTeam, gameStartHeight - 20 - sizeDifference);
             
            graphic.setColor(Color.RED);
            graphic.drawString(blueDifference, startPositionBlueTeam ,gameStartHeight - 20 - sizeDifference);
            
            
            
            int difference = (red - blue)/ScoreDifferenceWeight;

            if(difference >= GAME_WIDTH - 27){
                difference = GAME_WIDTH - 27;
            }
            
            Stroke stroke = new BasicStroke(20f);
            graphic2D.setStroke(stroke);
            graphic2D.drawLine(7 + GAME_WIDTH, gameBottomHeight + 10, 7+GAME_WIDTH - difference, gameBottomHeight + 10);
            stroke = new BasicStroke(2f);
            graphic2D.setStroke(stroke);
            
            
            //Hiện điểm
            graphic.setColor(Color.WHITE);
            blueWidth = graphic.getFontMetrics().stringWidth(blueScore);
            graphic.drawString(blueScore, startPositionBlueTeam, gameBottomHeight + 20 + sizeDifference);
            
            
            
            graphic.setFont(new Font("Segoe Print",Font.BOLD, sizeDifference + 10));
            redWidth = graphic.getFontMetrics().stringWidth(redScore);
            
            int scorePosition = 0;
            if((endPositionRedTeam - redWidth/2) >= (GAME_WIDTH - difference)){
                
                if((17 >= GAME_WIDTH - difference - redWidth/2))
                {
                    scorePosition = startPositionRedTeam;
                }
                else{
                    scorePosition = GAME_WIDTH - difference - redWidth/2;
                }
            }
            else {
                scorePosition = endPositionRedTeam - redWidth;
            }
            graphic.drawString(redScore,scorePosition, gameBottomHeight + 30 + sizeDifference);
                            
        }
        
        if(blue > red){
            redDifference = String.format("%1d", red - blue);
            blueDifference = "+" + (blue-red);
            
            graphic.setColor(Color.RED);
            graphic.drawString(redDifference,startPositionRedTeam, gameStartHeight - 20 - sizeDifference);
             
            graphic.setColor(Color.GREEN);
            graphic.drawString(blueDifference, startPositionBlueTeam ,gameStartHeight - 20 - sizeDifference);
            
            int difference = (blue - red)/ScoreDifferenceWeight;

            if(difference >= GAME_WIDTH - 25){
                difference = GAME_WIDTH - 25;
            }
            
            
            Stroke stroke = new BasicStroke(20f);
            graphic2D.setStroke(stroke);
            graphic2D.setColor(Color.BLUE);
            graphic2D.drawLine(startPositionBlueTeam + 13, gameBottomHeight + 10, startPositionBlueTeam + 13 + difference, gameBottomHeight + 10);
            stroke = new BasicStroke(2f);
            graphic2D.setStroke(stroke);
            
            
            //Hiện điểm
            graphic.setColor(Color.WHITE);
            redWidth = graphic.getFontMetrics().stringWidth(redScore);
            graphic.drawString(redScore, endPositionRedTeam - redWidth , gameBottomHeight + 20 + sizeDifference);
            
            
            graphic.setFont(new Font("Segoe Print",Font.BOLD, sizeDifference + 10));
            blueWidth = graphic.getFontMetrics().stringWidth(blueScore);
            
            int scorePosition = 0;
            
            
            if((startPositionBlueTeam + 13 + difference) >= (startPositionBlueTeam + blueWidth/2)){
                
                if((startPositionBlueTeam + GAME_WIDTH - blueWidth) <= (startPositionBlueTeam + difference - blueWidth/2))
                {
                    scorePosition = endPositionBlueTeam - blueWidth;

                }
                else{
                    scorePosition = (startPositionBlueTeam + difference + 13) -  blueWidth/2;
                }
            }
            else {
                scorePosition = startPositionBlueTeam;
               
            }
            graphic.drawString(blueScore,scorePosition, gameBottomHeight + 30 + sizeDifference);
        }

    }
    
    public void score(int redScore, int blueScore, boolean redState, boolean blueState){
        if(!redState && !blueState){       
            //Ðội đỏ thắng
            if(redScore > blueScore){
                redMatch++;
            }
        
            //Đội xanh thắng
            if(redScore < blueScore){
                blueMatch++;
            }    
        }
        

        
        if((redMatch == (int)(BO/2) + 1) || (blueMatch == (int)(BO/2)+1) || round == BO){
            GAME = true;
            if((redMatch == (int)(BO/2) + 1)){
                System.out.println(String.format("[Best of: %1d - Round: %2d] %3s|%4d : %5d     |%6s - %7s WINS ",BO,round, redName, redMatch, blueMatch,blueName, redName));
            }
            else{
                System.out.println(String.format("[Best of: %1d - Round: %2d] %3s|%4d : %5d     |%6s - %7s WINS",BO,round, redName, redMatch, blueMatch,blueName, blueName));
            }
        }
        else{
            System.out.println(String.format("[Best of: %1d - Round: %2d] %3s|%4d : %5d     |%6s ",BO,round, redName, redMatch, blueMatch,blueName));
            System.out.println("");
        }
    }
}
