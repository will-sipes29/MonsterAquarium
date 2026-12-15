import java.awt.*;

public class whale {

    //VARIABLE DECLARATION SECTION
    public int xpos;                //the x position
    public int ypos;                //the y position
    public int dx;                  //the speed of the hero in the x direction
    public int dy;                  //the speed of the hero in the y direction
    public int width;
    public int height;
    public boolean isAlive;         //a boolean to denote if the hero is alive or dead.
    public Rectangle hitbox;
    public boolean isPushing;
    public int trueXPos;
    public int trueYPos;
    public int topy;
    public int bottomy;
    public int rightx;
    public int leftx;

    public whale(int pXpos, int pYpos) {
        xpos = pXpos;
        ypos = pYpos;
        dx = ((int)(Math.random()*10))+5;
        dy = ((int)(Math.random()*10))+5;
        width = 250;
        height = 120;
        isAlive = true;
        trueXPos = xpos+width/2;
        trueYPos = ypos+height/2;
        topy = ypos;
        bottomy = ypos + height;
        rightx = xpos + width;
        leftx = xpos;
    } // constructor

    public void move() {
        xpos = xpos + dx;
        ypos = ypos + dy;
        topy = ypos;
        bottomy = ypos + height;
        rightx = xpos + width;
        leftx = xpos;
        bounce();
        hitbox = new Rectangle(xpos, ypos, width, height);
    }

    public void bounce(){
        if(xpos > 1200-width){
            dx = -1 * dx;
        }
        if(ypos > 800-height){
            dy = -1 * dy;
        }
        if(xpos < 0){
            dx = -1 * dx;
        }
        if(ypos < 250){
            dy = -1 * dy;
        }
    }
}






