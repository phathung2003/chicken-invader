package Main;

import Config.Resources;
import Config.Setting;
import Assest.Clock;
import Assest.BattleFiled;
import Assest.Introduce;
import Assest.KeyPress;
import Assest.Score;
import Object.Enemy;
import Assest.Notification;
import Assest.PlaySound;
import Object.Player;
import Object.RowEnemy;
import Object.Shot;

import javax.swing.*;
import java.awt.*;

import java.util.*;
import java.util.List;


public class Board extends JPanel implements Runnable, Setting, Resources{
    
    //Kích thước màn hình
    private final Dimension kichthuoc = new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT);
    
    //Màn chơi
    BattleFiled battleFiled;
    
    //Kẻ địch
    private List<Enemy> redAliens, blueAliens;
    private List<RowEnemy> redRow, blueRow;
    Spawn redSpawn, blueSpawn;
    
    //Người chơi
    public Player redPlayer, bluePlayer;
    
    private boolean redDie = false, blueDie = false;
    private int redDeathCountdown = TIME_REVIVE, blueDeathCountdown = TIME_REVIVE;
    
    //Đạn
    public Shot redShot, blueShot;
    
    //Thông báo
    private Notification notification;
    
    //Ðiểm
    public Score redScore,blueScore,rank,match;

    //Tiêu đề
    Introduce title;
    
    //Thread
    private Thread main, redThread, blueThread;

    //Tình trạng trò chơi
    public boolean redInGame = true, blueInGame = true;
    
    public boolean redStartGame = false, blueStartGame = false;
    public boolean startGame = false;
    public boolean startThread = true;
    public int countdown = START_COUNTDOWN;
    
    
    //Phím
    public KeyPress keyPress;
    
    //Âm nhạc
    private PlaySound playSound;
    
    public Mechanic red, blue;
    
    private Clock redTime, blueTime;
    
    
    public Board() {
        defaultStart();
    }
    
    public void defaultStart(){
        //Đặt kích thước màn hình
        this.setPreferredSize(kichthuoc);

        //Khai báo - Thông báo
        notification = new Notification();
        
        //Tiêu đề
        title = new Introduce();
        match = new Score();

        //Phím
        keyPress = new KeyPress();
        addKeyListener(new Keyboard(this));
        setFocusable(true);
        
        //Nhạc
        playSound = new PlaySound();
        
        gameStart();
    }
    
    
    public void gameStart(){
        //Khởi báo - Màn chơi
        battleFiled = new BattleFiled();
        rank = new Score();
        
        //Khởi tạo - Người chơi
        redPlayer = new Player(1);
        bluePlayer = new Player(2);
        
        //Khai báo - Điểm
        redScore = new Score();
        blueScore = new Score();
        
        redTime = new Clock(1);
        blueTime = new Clock(2);
        
        if(startThread){
            main = new Thread(this);
            main.start();
        }
   }
    

    private void gameplay() {
        //Khởi tạo - Người chơi
        redPlayer = new Player(1);
        bluePlayer = new Player(2);
        
        //Khởi tạo - Kẻ địch
        redAliens = new ArrayList<>();
        redRow = new ArrayList();
        redSpawn = new Spawn();
        redSpawn.SpawnEnemy(redAliens,redRow,1);
        
        
        blueAliens = new ArrayList<>();
        blueRow = new ArrayList<>();
        blueSpawn = new Spawn();
        blueSpawn.SpawnEnemy(blueAliens,blueRow, 2);
        
        //Khai báo - Đạn
        redShot = new Shot();
        blueShot = new Shot();
        
        //Khai báo - Điểm
        redScore = new Score();
        blueScore = new Score();

        red = new Mechanic(redPlayer,redAliens,redRow,redScore,redShot,redInGame,1);
        redThread = new Thread(red);
        
        blue = new Mechanic(bluePlayer,blueAliens,blueRow,blueScore,blueShot,blueInGame,2);
        blueThread = new Thread(blue);
        
        redThread.start();
        blueThread.start();
        
        redThread.setPriority(10);
        blueThread.setPriority(10);
        
        
        redTime = new Clock(1);
//         backgroundImage = toolkit.getImage("assets/Background.png");//intended to add bg but hasn't finished
//        blueTime = new Clock(2);
    }

    
    //Vẽ - Màn chơi (Dùng Graphics2D để tô viền)
    private void drawGameField(Graphics2D graphic){
        battleFiled.drawBattleFiled(graphic);
    }
    
    
    //Vẽ - Kẻ địch    
    private void drawEnemy(Graphics graphic) {
        if(redScore.enemyShot == ROWS * ALIEN_PER_ROW && red.gameState() || red.resetEnemy){
            if(!red.resetEnemy || Showcase){
                redScore.resetEnemy();
            }
            
            redAliens = new ArrayList<>();
            redRow = new ArrayList();
            redSpawn = new Spawn();
            redSpawn.SpawnEnemy(redAliens,redRow,1);
            redShot = new Shot();
            red.setResetEnemy(false, redAliens, redRow, redShot);
            red.difficultyIncrease(redScore.getLevel());
          

        }
        
        if(blueScore.enemyShot == ROWS * ALIEN_PER_ROW && blue.gameState() || blue.resetEnemy){
            if(!blue.resetEnemy || Showcase){
                blueScore.resetEnemy();
            }
            
            blueAliens = new ArrayList<>();
            blueRow = new ArrayList<>();
            blueSpawn = new Spawn();
            blueSpawn.SpawnEnemy(blueAliens,blueRow, 2);
            blueShot = new Shot();
            blue.setResetEnemy(false, blueAliens, blueRow, blueShot);
            blue.difficultyIncrease(blueScore.getLevel());
        }

        
        
        if(startGame){
            //Kẻ địch - Team đỏ
            if(red.gameState()){
                for (Enemy alien : redAliens) {

                    if (alien.isVisible()) {
                        graphic.drawImage(alien.getImage(), alien.getX(), alien.getY(), this);
                    }

                    if (alien.isDying()) {
                        alien.die();
                    }
                }
            }    
        
            //Kẻ địch - Team xanh
            if(blue.gameState()){
                for (Enemy alien : blueAliens) {

                    if (alien.isVisible()) {
                        graphic.drawImage(alien.getImage(), alien.getX(), alien.getY(), this);
                    }

                    if (alien.isDying()) {
                        alien.die();
                    }
                }
            }
        }
      
    }

    //Testing
    private void drawHitbox(Graphics graphic){
        if(red.gameState()){
            for (RowEnemy alien : redRow) {

                if (alien.isVisible()) {

                    graphic.drawImage(alien.getImage(), alien.getX(), alien.getY(), this);
                }

                if (alien.isDying()) {

                    alien.die();
                }
            }
        }
        
        if(blue.gameState()){
            for (RowEnemy alien : blueRow) {

                if (alien.isVisible()) {

                    graphic.drawImage(alien.getImage(), alien.getX(), alien.getY(), this);
                }

                if (alien.isDying()) {

                    alien.die();
                }
            }
        }
    }
    
    //Vẽ - Điểm
    public void drawScore(Graphics graphic) {
	redScore.draw(graphic,1,redPlayer.life());
        blueScore.draw(graphic,2,bluePlayer.life());
	Toolkit.getDefaultToolkit().sync();
    }
    
    //Vẽ - Người chơi
    private void drawPlayer(Graphics graphic){

        //Team đỏ - Còn sống
        if (redPlayer.isVisible() || Showcase) {
            graphic.drawImage(redPlayer.getImage(), redPlayer.getX(), redPlayer.getY(), this);
        }
        
        //Team đỏ - Bắn hạ
        if (redPlayer.isDying()) {
            redPlayer.die();
            blue.setOpponent(false);
            redInGame = false;
        }
        
        
        //Team xanh - Còn sống
        if(bluePlayer.isVisible() || Showcase){
            graphic.drawImage(bluePlayer.getImage(), bluePlayer.getX(), bluePlayer.getY(), this);
        }
        
        
        //Team  - Bắn hạ
        if (bluePlayer.isDying()) {
            bluePlayer.die();
            red.setOpponent(false);
            blueInGame = false;
        }
        
        if(!redInGame && !blueInGame && redStartGame && blueStartGame){
            match.score(redScore.getScore(), blueScore.getScore(), redInGame, blueInGame);
            redStartGame = false;
            blueStartGame = false;
            
            
            
            if(rank.getGAME()){
                playSound.play(GAMESound);
            }
            else{
                playSound.play(roundEndSound);
            }
        }
        
    }

    //Vẽ - Đạn [Người chơi]
    private void drawShot(Graphics graphic) {

        //Team đỏ
        if (redShot.isVisible() && redInGame) {

            graphic.drawImage(redShot.getImage(), redShot.getX(), redShot.getY(), this);
        }
        
        //Team xanh
        if (blueShot.isVisible() && blueInGame) {

            graphic.drawImage(blueShot.getImage(), blueShot.getX(), blueShot.getY(), this);
        }
    }

    
    //Vẽ - Đạn [Kẻ địch]
    private void drawBombing(Graphics graphic) {
        //Team đỏ - Còn chạy
        if(red.gameState()){

            for (Enemy a : redAliens) {

                var b = a.getBomb();

                if (!b.isDestroyed()) {

                    graphic.drawImage(b.getImage(), b.getX(), b.getY(), this);
                }
            }
        }    
       
        //Team xanh - Còn 
        if(blue.gameState()){

            for (Enemy a : blueAliens) {

                var b = a.getBomb();

                if (!b.isDestroyed()) {
                    graphic.drawImage(b.getImage(), b.getX(), b.getY(), this);
                }
            }
        }
    }
    
    
    //Vẽ - Thông báo
    private void drawNotification(Graphics graphic, String text,int type){
        if(!redInGame && !blueInGame){
            notification.ThongBaoNguoiThang(graphic, redScore.getScore(), blueScore.getScore(), title.getResetAll());
        }
        else{
            notification.ThongBao(graphic, text,type);
        }

    }

    //Vẽ - Thời gian
    private void drawClock(Graphics graphic){
        if(startGame){
            redTime.drawTime(graphic,red.getTime(),red.isOverTime(),redInGame);
            blueTime.drawTime(graphic,blue.getTime(),blue.isOverTime(),blueInGame); 
        }
    }
    
    //Vẽ - Xếp hạng
    private void drawRanking(Graphics graphic){
        rank.ranking(redScore.getScore(), blueScore.getScore(), graphic);
        rank.scoreDifference(redScore.getScore(), blueScore.getScore(), graphic, (Graphics2D)graphic);
    }
    
    //Vẽ - Sẵn sàng
    private void drawReady(Graphics graphic){
        battleFiled.redReady(redStartGame, graphic);
        battleFiled.blueReady(blueStartGame, graphic);
    }
    
    //Vẽ - Sẵn sàng
    private void drawCountdown(Graphics graphic){
        if(!startGame){
            battleFiled.countdownBlue(graphic, countdown);
            battleFiled.countdownRed(graphic, countdown);
        }
        else{
            if(redDie){
                battleFiled.countdownRed(graphic, redDeathCountdown); 
            }
            if(blueDie){
                battleFiled.countdownBlue(graphic, blueDeathCountdown); 
            }
        }

    }
    
    //Vẽ - Ấn phím
    private void drawKeyPress(Graphics graphic){
        keyPress.setGraphic((Graphics2D)graphic);
    }
    

    @Override
    public void paintComponent(Graphics graphic) {
        super.paintComponent(graphic);
        doDrawing(graphic);
    }

    
    private void doDrawing(Graphics graphic) {
        graphic.setColor(Color.BLACK);
        graphic.fillRect(0, 0, WINDOW_WIDTH, WINDOW_HEIGHT);
        
        drawKeyPress(graphic);        
        drawGameField((Graphics2D)graphic);   
        drawPlayer(graphic);
        drawScore(graphic);    
        title.draw(graphic, match.getMatch(), match.getRedScore(), match.getBlueScore());

        if(startGame){
            if(Showcase && Hitbox){
                drawHitbox(graphic);
            }
            drawRanking(graphic);
            drawEnemy(graphic);
            drawShot(graphic);
            drawBombing(graphic);
            drawClock(graphic);
            
            if(!red.gameState()){
                drawNotification(graphic,"Game over !",1);
            }
            
            if(!blue.gameState()){
                drawNotification(graphic,"Game over !",2);
            }
        }
        if(!startGame){
            drawReady(graphic);
            
            if(redStartGame && blueStartGame){
                drawCountdown(graphic);
            }
            else{
                title.showTutorial();
            }
        }
        else{
            if(red.countdown && startGame && redInGame){
            
                if(!redDie){
                    redDeathCountdown = TIME_REVIVE;
                    redDie = true;
                }
            }
            
            if(blue.countdown && startGame && blueInGame){
            
                if(!blueDie){
                    blueDeathCountdown = TIME_REVIVE;
                    blueDie = true;
                }
            }
            
            drawCountdown(graphic);
        }
        Toolkit.getDefaultToolkit().sync();
    }
    
     @Override
    public void run() {
        //Game loop
        long lastTime = System.nanoTime();
        double amountOfTicks = 144.0;
        double ns = 1000000000 / amountOfTicks;

        double delta = 0;
        long timer = System.currentTimeMillis();
        int updates = 0;
//        int frames = 0;
        
        while(startThread) {
            long now = System.nanoTime();
            delta += (now -lastTime)/ns;
            lastTime = now;

            if(delta >=1) {
                updates++;
                delta--;
	    }
            repaint();
//            frames++;
            
            if(System.currentTimeMillis() - timer > 1000){
                timer += 1000;
//                System.out.println("Screen: " + " FPS: " + frames + " TICK: " + updates );
//                frames = 0;
           

            boolean done = false;
            boolean doneRed = false;
            boolean doneBlue = false;
            

            if(!startGame){
                if(done){
                    done = false;
                    countdown = START_COUNTDOWN;
                }
                
                
                if(redStartGame && blueStartGame && !startGame && !done){
                    if(countdown == START_COUNTDOWN){
                        playSound.play(startRoundSound);
                    }
                    done = countDownThread(countdown);  
                    countdown--;
                }
                if(done){
                    System.out.println("--------------");
                    System.out.println("Game Started !");
                    System.out.println("--------------");
                    gameplay();
                    startGame = true; 
                }
            }
            else{
                warningTime();
                
                if(doneRed){
                    doneRed = false;
                    try {
                        redThread.sleep(500);
                    } catch (InterruptedException ex) {
                        System.out.println("Sleep Error");
                    }
                }
                
                if(doneBlue){
                    doneBlue = false;
                    try {
                        blueThread.sleep(500);
                    } catch (InterruptedException ex) {
                        System.out.println("Sleep Error");
                    }
                }
                
                if(redDie && (redInGame || blueInGame)){
                    if(!doneRed){
                        doneRed = countDownThread(redDeathCountdown);
                        redDeathCountdown--;
                    }
                    if(doneRed){
                        red.setDieProcess(true);
                        red.setCountdown(false);
                        redDie = false;
                    }

                }
                if(redDie && !redInGame && !blueInGame){
                    red.setDieProcess(true);
                    red.setCountdown(false);
                    redDie = false;
                }
                
                
                if(blueDie && (redInGame || blueInGame)){
                    if(!doneBlue){
                        doneBlue = countDownThread(blueDeathCountdown);
                        blueDeathCountdown--;
                    }
                    if(doneBlue){
                        blue.setDieProcess(true);
                        blue.setCountdown(false);
                        blueDie = false;
                    }
                }
                if(blueDie && !redInGame && !blueInGame){
                    blue.setDieProcess(true);
                    blue.setCountdown(false);
                    blueDie = false;
                }
            }
        
            repaint();    
                updates = 0;
            }
            
        }
        System.out.println("----------------");
        System.out.println("Main Thread Stop");
        System.out.println("---------------- \n");
    }

    //Khởi tạo luồng đếm ngược
    private boolean countDownThread(int number){
        if(number == 0){
            return true;
        }
        
        if(number > 0){
        }
        return false;
    }
    
    //Countdown
    private void warningTime(){
        int time = 0;
        boolean overtime = false;
        if(redInGame){
            
            time = red.getTime();
            overtime = red.isOverTime();
        }
        if(blueInGame){
            time = blue.getTime();
            overtime = blue.isOverTime();
        }
        
        //Giờ chính
        if((redInGame || blueInGame) && !overtime){
            switch (time) {
                case 61 -> playSound.play(second60Sound);
            
                case 31 -> playSound.play(second30Sound);
                
                case 11 -> playSound.play(second10Sound);
                
                case 10 -> playSound.play(second09Sound);
                
                case 9 -> playSound.play(second08Sound);
                
                case 8 -> playSound.play(second07Sound);
                
                case 7 -> playSound.play(second06Sound);
                
                case 6 -> playSound.play(second05Sound);
                
                case 5 -> playSound.play(second04Sound);
                
                case 4 -> playSound.play(second03Sound);
                
                case 3 -> playSound.play(second02Sound);
                
                case 2 -> playSound.play(second01Sound);
            }
        }
        
        else 
            if(redInGame || blueInGame && overtime){
                
                if( (60 <= OVERTIME - NOTIFICATION_DURATION*2 && time == 61) ){
                    playSound.play(Resources.second60Sound);
                }
                
                if(30 <= OVERTIME - NOTIFICATION_DURATION*2 && time == 31){
                    playSound.play(Resources.second30Sound);
                }
                
                if(time <= (OVERTIME - NOTIFICATION_DURATION*2) + 1){
                    switch (time) {

                        case 11 -> playSound.play(second10Sound);
                
                        case 10 -> playSound.play(second09Sound);
                
                        case 9 -> playSound.play(second08Sound);
                
                        case 8 -> playSound.play(second07Sound);
                
                        case 7 -> playSound.play(second06Sound);
                
                        case 6 -> playSound.play(second05Sound);
                
                        case 5 -> playSound.play(second04Sound);
                
                        case 4 -> playSound.play(second03Sound);
                
                        case 3 -> playSound.play(second02Sound);
                
                        case 2 -> playSound.play(second01Sound);
                    }
                }
            } 
        }
}
