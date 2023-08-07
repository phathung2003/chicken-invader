package Main;

import Config.checkStats;
import Config.Setting;
import Object.Enemy;
import Object.RowEnemy;

import java.util.List;

public class Spawn extends checkStats implements Setting{
    
    public Spawn(){
        
    }
    
    
    public void SpawnEnemy(List enemys,List rowEnemys, int type){
        
        int startPosition;
        
        //Chiều di chuyển của địch: -1: Qua trái | 0: Đứng yên | 1: Qua phải
        int direction = 0;
        
        Enemy enemy;
        RowEnemy enemyRow;
        //Số dòng
        for (int row = 1; row <= ROWS ; row++) {
            
            //Nếu dòng số chẵn --> Di chuyển qua trái --> Direction = -1;
            if(row % 2 == 0)
            {
                direction = -1;
            }
            //Nếu dòng số lẻ --> Di chuyển qua phải --> Direction = 1;
            if(row % 2 == 1)
            {
                direction = 1;
            }
                
            
            //Số kẻ địch/dòng
            for (int j = 1; j <= ALIEN_PER_ROW; j++) {
                switch (type) {

                    case 1:

                        startPosition = GAME_WIDTH/2 - ( (int)(ALIEN_WIDTH * HE_SO_CACH) * ALIEN_PER_ROW/2) - 20;
                         
                        enemy = new Enemy(startPosition + (int)(ALIEN_WIDTH* HE_SO_CACH) * j, gameStartHeight + 5 + (int)(ALIEN_HEIGHT* HE_SO_DONG) * row, direction);
                        enemys.add(enemy);
                       
                        if(j == ALIEN_PER_ROW){
                            enemyRow = new RowEnemy(startPosition + (int)(ALIEN_WIDTH* HE_SO_CACH), gameStartHeight + 5 + (int)(ALIEN_HEIGHT* HE_SO_DONG) * row, startPosition + (int)(ALIEN_WIDTH* HE_SO_CACH) * j,direction );
                            rowEnemys.add(enemyRow);
                        }
                        break;
                    
                    case 2:
                        startPosition = WINDOW_WIDTH - GAME_WIDTH/2 - ( (int)(ALIEN_WIDTH * HE_SO_CACH) * ALIEN_PER_ROW/2) - 60 ;
                        
                        enemy = new Enemy(startPosition + (int)(ALIEN_WIDTH* HE_SO_CACH) * j, gameStartHeight + 5 + (int)(ALIEN_HEIGHT* HE_SO_DONG) * row, direction);
                        enemys.add(enemy);
                        
                        if(j == ALIEN_PER_ROW){
                            enemyRow = new RowEnemy(startPosition + (int)(ALIEN_WIDTH* HE_SO_CACH), gameStartHeight + 5 + (int)(ALIEN_HEIGHT* HE_SO_DONG) * row, startPosition + (int)(ALIEN_WIDTH* HE_SO_CACH) * j,direction );
                            rowEnemys.add(enemyRow);
                        }
                        
                        break;
                }
            }
        }                  
    }
}
