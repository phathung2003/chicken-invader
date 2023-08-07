package Assest;

import Config.Resources;
import Main.Board;
import javax.swing.*;

public class GameFrame extends JFrame {

    public GameFrame(){ 
        Board gamescreen = new Board();
        
        this.add(gamescreen);

        setTitle("Chicken Invaders [Project - HK5]");
        this.setIconImage(new ImageIcon(getClass().getResource(Resources.enemyImage)).getImage());
        this.setResizable(false);
	this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(null);
        this.setLayout(null);
        this.setVisible(true);
    }

}
