
package snakegame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Board extends JPanel implements ActionListener {//to make board a panel
    private Image apple;
    private Image dot;
    private Image head;
    
    private int RANDOM_POSITION=29;
    
    private int apple_x;
    private int apple_y;
    
    private final int ALL_DOTS=900;
    private final int DOT_SIZE=10;
    
    private final int x[]= new int[ALL_DOTS];//for horizontal
    private final int y[] =new int[ALL_DOTS];//for vertical
    
    private boolean leftDirection=false;
    private boolean rightDirection=true;
    private boolean upDirection=false;
    private boolean downDirection=false;
    
    private boolean ingame=true;
    
    
    private int dots;
    
    private Timer timer;
    
    
    Board(){
        addKeyListener(new TAdapter());
        
        setBackground(Color.BLACK);//to change the colour of the frame.
        setPreferredSize(new Dimension(300,300));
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
            y[i]=50;
            x[i]=50-i*DOT_SIZE;
        }
        
        locateApple(); 
        
        timer=new Timer(140,this);
        timer.start();
        
    }
    
    public void locateApple(){
        int r=(int)(Math.random()*RANDOM_POSITION);
        apple_x=r*DOT_SIZE;
        
        r=(int)(Math.random()*RANDOM_POSITION);
        apple_y=r*DOT_SIZE;
    }
    
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        
        draw(g);
    }
    
    public void draw(Graphics g){
        if(ingame){
            g.drawImage(apple,apple_x,apple_y,this);
        
            for(int i=0;i<dots;i++){
                if(i==0){
                    g.drawImage(head, x[i], y[i], this);
                }
                else{
                    g.drawImage(dot, x[i], y[i], this); 
                }
            }
            Toolkit.getDefaultToolkit().sync();
            
        }
        else{
            gameOver(g);
        }
        
    }
    
    public void gameOver(Graphics g){
        String msg="Game Over";
        Font font=new Font("SAN_SERIF",Font.BOLD,20);
        FontMetrics metrices=getFontMetrics(font);
        
        g.setColor(Color.WHITE);
        g.setFont(font);
        g.drawString(msg,(300-metrices.stringWidth(msg))/2,300/2);
    }
    
    public void move(){
        for(int i=dots-1;i>0;i--){
            x[i]=x[i-1];
            y[i]=y[i-1];
        }
        if(leftDirection){
            x[0]-=DOT_SIZE;    
        }
        if(rightDirection){
            x[0]+=DOT_SIZE;    
        }
        if(upDirection){
            y[0]-=DOT_SIZE;    
        }
        if(downDirection){
            y[0]+=DOT_SIZE;    
        }
        
        
        
    }
    
    public void checkApple(){
        if(x[0]==apple_x &&(y[0]==apple_y)){
            dots++;
            locateApple();
        }
    }
    
    public void checkCollision() {
    for (int i = dots - 1; i > 0; i--) {
        if ((i > 4) && (x[0] == x[i]) && (y[0] == y[i])) {
            ingame = false;
        }
    }

    if (y[0] >= 300 || y[0] < 0 || x[0] >= 300 || x[0] < 0) {
        ingame = false;
    }

    if (!ingame) {
        timer.stop();
    }
}

    public void actionPerformed(ActionEvent ae){
        if(ingame){
            checkApple();
            checkCollision();
            move();
        }
        
        repaint();//same as pack
    }
    
    //to determine the key which we press
    public class TAdapter extends KeyAdapter{
        public void keyPressed(KeyEvent e){
            int key=e.getKeyCode();
            
            if(key==KeyEvent.VK_LEFT &&(!rightDirection)){
                leftDirection=true;
                upDirection=false;
                downDirection=false;
            }
            
            if(key==KeyEvent.VK_RIGHT &&(!leftDirection)){
                rightDirection=true;
                upDirection=false;
                downDirection=false;
            }
            if(key==KeyEvent.VK_UP&&(!downDirection)){
                leftDirection=false;
                rightDirection=false;
                upDirection=true;
            }
            if(key==KeyEvent.VK_DOWN&&(!upDirection)){
                leftDirection=false;
                rightDirection=false;
                downDirection=true;
            }
        }
    }
}
