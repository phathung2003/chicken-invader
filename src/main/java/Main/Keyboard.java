package Main;

import Config.Setting;
import Object.Shot;
import java.awt.event.*;
import java.awt.event.KeyEvent;

public class Keyboard extends KeyAdapter implements Setting{

    private Board board;
    
    public Keyboard(Board board){
        this.board = board;
    }   
        
    @Override
    public void keyReleased(KeyEvent e) {
            board.redPlayer.keyReleased(e);
            board.bluePlayer.keyReleased(e);
            board.keyPress.keyReleased(e);
        }

    @Override
    public void keyPressed(KeyEvent e) {
            board.keyPress.keyPressed(e);
            
            if(board.startGame){
                keyPlay(e);
            }
            else{
                int key = e.getKeyCode();

                if (key == redShoot && !board.redStartGame) {  
                    redConfirm();
                }
            
                if (key == blueShoot && !board.blueStartGame){
                    blueConfirm();               
                }
                
                startThreading();
            }
        }
        
    
    //Ðội đỏ xác nhận chơi
    private void redConfirm(){
        board.redStartGame = true;
        board.redInGame = true;
        
        System.out.println("Team Red Ready");
        board.repaint();
    }
    
    //Ðội xanh xác nhận chơi
    private void blueConfirm(){
        board.blueStartGame = true;
        board.blueInGame = true;
        System.out.println("Team Blue Ready");
        board.repaint();
    }
    
    //Khởi tạo luồng
    private void startThreading(){
        if(board.redStartGame && board.blueStartGame && !board.startThread){
            board.startThread = true;
            board.countdown = START_COUNTDOWN;
            board.gameStart();
        }
    }
    
    private void keyPlay(KeyEvent e){
        board.redPlayer.keyPressed(e,board.red.getPlayerSpeed());
        board.bluePlayer.keyPressed(e,board.blue.getPlayerSpeed());
            
        int x1 = board.redPlayer.getX();
        int y1 = board.redPlayer.getY();
            
        int x2 = board.bluePlayer.getX();
        int y2 = board.bluePlayer.getY();
                
        int key = e.getKeyCode();
        
        
        //Đạn - Team đỏ
        if (key == redShoot) {
                
            if (!board.redShot.isVisible()) {
                board.redShot = new Shot(x1, y1);
                board.red.addShot(board.redShot);
            }
        }
        
        //Đạn - Team 
        if (key == blueShoot){
            if (!board.blueShot.isVisible()) {
                board.blueShot = new Shot(x2, y2);
                board.blue.addShot(board.blueShot);
            }
    
        }  
        
        if(!board.redStartGame && !board.blueStartGame && !board.title.getResetAll() && key == startRound){
            board.startThread = false;
            board.startGame = false;
            if(board.redScore.getScore() != board.blueScore.getScore()){
                board.match.newRound();
            }

            board.gameStart();
        }
        
        if (key == resetAll && board.title.getResetAll()){
            board.startGame = false;  
            board.startThread = false;
            System.out.println("\n----------------");
            System.out.println("New Game");
            System.out.println("---------------- \n");
            board.defaultStart();
        }
    }
}
