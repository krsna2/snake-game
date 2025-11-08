
package snakegame;

import javax.swing.*;

public class SnakeGame extends JFrame{
    SnakeGame(){
        super("Snake Game");
        add(new Board());
        pack();//refresh the frame even if the frame is open.
        
        
//        setLocation(700,100);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true); //give us the frame       
    }

    public static void main(String[] args) {
        new SnakeGame();
//        SnakeGame s=new SnakeGame();

    }
    
}
