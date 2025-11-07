
package snakegame;
import javax.swing.*;
import java.awt.*;

public class Board extends JPanel {//to make board a panel
    private Image apple;
    private Image dot;
    private Image head;
    
    private int dots;
    
    
    Board(){
        setBackground(Color.BLACK);//to change the colour of the frame.
        setFocusable(true);//to set the frame on focus,otherwise we need to click on it to make it focus.
        
        loadImages();//we need to load the images before initialize the game.
        initGame();  //initialize the game.
    }
    
    
    public void loadImages(){
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("snakegame/icons/apple.png"));
        apple=i1.getImage();
        
        ImageIcon i2=new ImageIcon(ClassLoader.getSystemResource("snakegame/icons/dot.png"));
        dot=i2.getImage();
        
        ImageIcon i3=new ImageIcon(ClassLoader.getSystemResource("snakegame/icons/head.png"));
        head=i3.getImage();
        
    }
    
    
    public void initGame(){
        dots=3;//the initial length of the snake.
        
        for(int i=0;i<dots;i++){ //coz the length of the snake increase gradually, as it ate the apple.
            
        }
        
        
    }
}
