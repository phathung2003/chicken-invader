package Main;

import Config.Resources;
import Config.Setting;
import Assest.Score;
import Config.checkStats;
import Assest.PlaySound;
import Object.Enemy;
import Object.Player;
import Object.RowEnemy;
import Object.Shot;

import java.util.*;
import javax.swing.*;

public class Mechanic extends checkStats implements Runnable, Setting, Resources{
    
    //Địch
    private List<Enemy> enemy;
    private List<RowEnemy> rowEnemy;

    //Người chơi
    private final Player player;

    //Đạn
    private Shot shot;
    
    //Ðiểm
    public Score score;
    
    //Tình trạng trò chơi
    private boolean inGame;
   
    //Tổng thời gian chơi
    private int timePlay;

    //Team đỏ: 1 | Team xanh: 0
    private int type;
    
    
    //Tăng độ khó
    private int bombSpeed = 3;
    private int moveSpeed = 2;
    private int bombChance = 0;
    
    private int SPEED;
    
    //Xử lý chết
    boolean dieProcess = true;
    
    //Reset kẻ địch
    boolean resetEnemy = false;
    
    //Bắt đầu đếm ngược
    boolean countdown = false;
    
    //Quá giờ
    boolean overtime = false;
    
    //Overtime
    boolean opponent = true;
    
//Constructor
    public Mechanic(Player team, List<Enemy> enemy,List<RowEnemy> row, Score diem,Shot dan,boolean status, int player){
        this.player = team;
        this.type = player;
        this.enemy = enemy;
        this.rowEnemy = row;
        this.score = diem;
        this.shot = dan;
        this.inGame = status;
        SPEED = START_LEVEL + SPEED - 1;
        if(TIME > 0){
            timePlay = TIME;
        }
        else{
            timePlay = OVERTIME;
            overtime = true;
        }
    }
    
    
    //Nạp đạn
    public void addShot(Shot dan){
        this.shot = dan;
    }

    
    //Trạng thái
    public boolean gameState(){
        return inGame;
    }
    
    
    public void setGameState(boolean state){
        this.inGame = state;
    }
    
    //Thời gian
    public int getTime(){
        return timePlay;
    }
    
    //Quá giờ
    public boolean isOverTime(){
        return overtime;
    }
   
    
    //Tốc độ người chơi
    public int getPlayerSpeed(){
        return moveSpeed + 3;
    }
    
    //Cập nhật đối phương
    public void setOpponent(boolean status){
        this.opponent = status;
    }
    
    //Trạng thái xử lý chết
    public boolean getResetEnemy(){
        return resetEnemy;
    }
    
    public void setResetEnemy(boolean state, List<Enemy> enemy, List<RowEnemy> row, Shot dan){
        this.enemy = enemy;
        this.rowEnemy = row;
        this.resetEnemy = state;
        this.shot = dan;
        
    }
    
    public boolean getCountdown(){
        return countdown;
    }
    
    public void setCountdown(boolean state){
        this.countdown = state;
    }
        
    public void setDieProcess(boolean state){
        this.dieProcess = state;
    }
   
    
    //Thread
    @Override
    public void run() {
        //Game loop
        long lastTime = System.nanoTime();
        double amountOfTicks = 60.0 + SPEED;
        double ns = 1000000000 / amountOfTicks;

        double delta = 0;
        long timer = System.currentTimeMillis();
        int updates = 0;

        while(inGame) {
            long now = System.nanoTime();
            delta += (now -lastTime)/ns;
            lastTime = now;

            if(delta >=1) {
                if(dieProcess){
                    update();
                }
                updates++;
                delta--;
	    }

            
            if(System.currentTimeMillis() - timer > 1000){
                timer += 1000;
//                System.out.println("Player: " + type + " FPS: " + frames + " TICK: " + updates );
                updates = 0;
                
                TimeSwitch();
                
                if(!dieProcess && !countdown && !resetEnemy){
                    countdown = true;    
                    resetEnemy = true;
        
                    player.initPlayer();
                    score.enemyShot = 0;
                    System.out.println("Player " + type + " life left: "  + player.life());
                    System.out.println("");
                }
            }
        }
        System.out.println("Player: " + type + " Thread Stop !");
        System.out.println("");
    }
    
    //Cập nhật trạng thái
    private void update() {

        //Người chơi
        player.move();

        //Đạn bắn
        playerShot();

        
        //Kẻ địch
        for (RowEnemy rows : rowEnemy) {  
            switch (type) {
                case 1 -> redEnemyRetriction(rows);
            
                case 2 -> blueEnemyRetriction(rows);
                }
            }
        
            moveLeftRight();
        
            //Đạn kẻ địch
            bomb();
    }
    
    //Chuyển hướng - Đội đỏ
    private void redEnemyRetriction(RowEnemy enemy){ 
        int xStart = enemy.getX();
        int xEnd = enemy.getTotalLength();
        int y = enemy.getY();

        //Chiều di chuyển của địch: -1: Qua trái | 0: Đứng yên | 1: Qua phải
        int direction = enemy.getDirection();        
        
        //Đụng rìa trái
        if (xEnd >= GAME_WIDTH - 10 && direction != -1) { 
            moveDown(-1,y,enemy);
            
        }

        //Ðụng rìa phải
        if (xStart <= 21 && direction != 1) {
            moveDown(1,y,enemy);
        }
    }
    
    //Chuyển hướng - Đội xanh
    private void blueEnemyRetriction(RowEnemy enemy){
        int xStart = enemy.getX();
        int xEnd = enemy.getTotalLength();
        int y = enemy.getY();
        
        //Chiều di chuyển của địch: -1: Qua trái | 0: Đứng yên | 1: Qua phải
        int direction = enemy.getDirection();                
 
        //Đụng rìa phải
        if (xEnd >= WINDOW_WIDTH - 50 && direction != -1) {
            moveDown(-1,y,enemy);
        }

        //Ðụng rìa trái
        if (xStart <= WINDOW_WIDTH - GAME_WIDTH - 19 && direction != 1) {
            moveDown(1,y,enemy);
        }
    }
    
    //Đi xuống
    private void moveDown(int direction, int y, RowEnemy row){
        
        //Tọa độ Y mặt đất
        int ground = (groundHeigth - PLAYER_HEIGHT - ALIEN_HEIGHT - 10);
        
        //Nếu lượt sau đụng mặt đất thì cho kết thúc
        if(ground <= y + GO_DOWN){
            if(!Showcase){
               player.death();
               dieProcess = false;
                
                        
                if(player.life() <= 0){
                    inGame = false;
                    player.setDying(true);
                    System.out.println("Player " + type + " GAME OVER because Enemy hitting the ground !");
                }
                else{
                     System.out.println("Player " + type + " die because enemy hitting the ground !");
                }
            }
            else{
                resetEnemy = true;
            }
           
        }
        
        //Cập nhật tọa độ Y
        else{    
            for (Enemy alien : enemy) {
                if(alien.getY() == y){
                    alien.setDirection(direction);
                    alien.setY(alien.getY() + GO_DOWN);
                }
            
                row.setDirection(direction);
                row.setY(y + GO_DOWN);    
            }
        }    
    }
    
    //Di chuyển Trái - Phải
    private void moveLeftRight(){
        
        for (Enemy alien : enemy) {
            if (alien.isVisible()) {
                alien.move(alien.getDirection() * moveSpeed);
            }
        }
        //Hàng kẻ địch

        for (RowEnemy rowEnemy : rowEnemy) {
            if (rowEnemy.isVisible()) {
                rowEnemy.move(rowEnemy.getDirection() * moveSpeed);
            }
        }
    }
    
    
    //Bắn đạn
    private void playerShot(){
        if (shot.isVisible()) {

            int shotX = shot.getX();
            int shotY = shot.getY();

            for (Enemy alien : enemy) {

                int alienX = alien.getX();
                int alienY = alien.getY();

                if (alien.isVisible() && shot.isVisible()) {
                    if (shotX >= (alienX)
                            && (shotX - BULLET_WIDTH) <= (alienX + ALIEN_WIDTH)
                            && shotY >= (alienY)
                            && (shotY - BULLET_HEIGHT) <= (alienY + ALIEN_HEIGHT)) {

                        var ii = new ImageIcon(getClass().getResource(deathImage));
                        alien.setImage(ii.getImage());
                        alien.setDying(true);
                        
                        
                        //Cập nhật số hàng
                        for(RowEnemy row : rowEnemy){
                            
                            //Trừ kẻ địch trong hàng đó
                            if(row.getY() == alienY){
                                row.enemyKill();
                            }
                            
                            //Nếu hết kẻ địch --> Triệt tiêu 
                            if(row.getTotalEnemyPerRow() == 0){
                                row.setDying(true);
                            }
                        }
                        
                        score.Point += ((groundHeigth - PLAYER_HEIGHT - alien.getY())/GO_DOWN) * score.getLevel();
                        score.enemyShot++;
                        shot.die();
                    }
                }
            }

            //Tốc độ đạn bắn
            int y = shot.getY();
            y -= 20;

            if (y <= gameStartHeight) {
                shot.die();
                if(score.Point - score.getLevel() <= 0){
                    score.Point = 0;
                }
                else
                {
                    score.Point -= score.getLevel();
                }
                
            } else {
                shot.setY(y);
            }
        }
    }
    
    
    //Thả bom
    private void bomb(){
        var generator = new Random();

        for (Enemy alien : enemy) {

            //Tỷ lệ bắn ( Giảm dần --> Tăng tần suất bắn)
      
            int tyLe = 101;
            int shot = 1;
            
            //Tỷ lệ mặc định = 0%
            if(CHANCE == 0){
                shot = 0;
//                tyLe = 0;
            }
            //Tỷ lệ thăng tiến lên quá 90%
            else if(101 - CHANCE - bombChance >= 10){
                tyLe = 100 - CHANCE - bombChance;
                shot = generator.nextInt(tyLe + 1);
            }
            else{
                tyLe = 10;
                shot = generator.nextInt(tyLe + 1);
            }
            
            

            var bomb = alien.getBomb();

            if (shot == 1 && alien.isVisible() && bomb.isDestroyed()) {

                bomb.setDestroyed(false);
                bomb.setX(alien.getX());
                bomb.setY(alien.getY());
            }

            int bombX = bomb.getX();
            int bombY = bomb.getY();
            
            int playerX = player.getX();
            int playerY = player.getY();

            if (player.isVisible() && !bomb.isDestroyed()) {

                if (bombX >= (playerX)
                        && (bombX - BOMB_WIDTH) <= (playerX + PLAYER_WIDTH)
                        && bombY >= (playerY)
                        && (bombY - BOMB_HEIGHT) <= (playerY + PLAYER_HEIGHT)
                        && !Showcase) {

                    var ii = new ImageIcon(getClass().getResource(deathImage));
                    player.setImage(ii.getImage());

                    bomb.setDestroyed(true);
                    player.death();
                    dieProcess = false;
                    
                    if(player.life() <= 0){
                        player.setDying(true);
                        inGame = false;
                        System.out.println("Player " + type + " GAME OVER by hit a bomb");
                    }
                    else{
                        System.out.println("Player " + type + " die by hit a bomb");
                    }
                    
                }
            }

            if (!bomb.isDestroyed()) {
                
                //Tốc độ bom rơi
                bomb.setY(bomb.getY() + bombSpeed);

                
                //Nếu bomb rơi xuống mặt đất --> Loại bỏ
                if (bomb.getY() >= groundHeigth  - BOMB_HEIGHT) {

                    bomb.setDestroyed(true);
                }
            }
        }
    }
    
    //Tăng độ khó
    public void difficultyIncrease(int level){

        SPEED = level + SPEED - 1;
        bombChance = 10*(level);
    }
    
    //Thời gian
    private void TimeSwitch(){
        timePlay--;
        if(timePlay == 0 && !opponent){
            inGame = false;
            player.setDying(true);
        }
        
        if(timePlay <= 0 && inGame && !overtime && opponent){
            PlaySound sound = new PlaySound();
            sound.play(suddenDeathSound);
            overtime = true;
            player.suddenDeath();
            timePlay = OVERTIME;
        }

        if(timePlay == 0 && overtime && inGame){
            inGame = false;
            player.setDying(true);
        }


    }
    
}
