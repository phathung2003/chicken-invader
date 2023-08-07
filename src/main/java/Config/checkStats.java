package Config;

import Config.Setting;

public class checkStats implements Setting{
    public static int groundHeigth;
    
    public static int gameStartHeight;
    public static int gameCenterHeight;
    public static int gameBottomHeight;
    
    public static int startPositionRedTeam = 20;
    public static int centerPositionRedTeam = startPositionRedTeam + GAME_WIDTH/2;
    public static int endPositionRedTeam = startPositionRedTeam + GAME_WIDTH;
    
    public static int startPositionBlueTeam = WINDOW_WIDTH - (GAME_WIDTH + 20);
    public static int centerPositionBlueTeam = startPositionBlueTeam + GAME_WIDTH/2;
    public static int endPositionBlueTeam = startPositionBlueTeam + GAME_WIDTH;
    
    public checkStats(){
        checking();
    }
        
    private void checking(){
        if(GROUND >= 0){
            double height = WINDOW_HEIGHT * 0.85  - GROUND;
            groundHeigth = (int)height;
        }
        
        gameStartHeight = (int) (GAME_HEIGHT * 0.45);   
        gameCenterHeight = gameStartHeight + GAME_HEIGHT/2;
        gameBottomHeight = gameStartHeight + GAME_HEIGHT;

        
    }
}
