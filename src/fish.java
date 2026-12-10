import java.awt.*;

public class fish {

    //VARIABLE DECLARATION SECTION
    public int xpos;                //the x position
    public int ypos;                //the y position
    public int dx;                  //the speed of the hero in the x direction
    public int dy;                  //the speed of the hero in the y direction
    public int width;
    public int height;
    public boolean isAlive;         //a boolean to denote if the hero is alive or dead.
    public Rectangle hitbox;
    public int trueXPos;
    public int trueYPos;

    public fish(int pXpos, int pYpos) {
        xpos = pXpos;
        ypos = pYpos;
        dx = -10;
        dy = 10;
        width = 80;
        height = 60;
        isAlive = true;
        trueXPos = xpos+width/2;
        trueYPos = ypos+height/2;
    } // constructor

    public void move() {
        xpos = xpos + dx;
        ypos = ypos + dy;
        wrap();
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
    public void wrap(){
        if (xpos > 1200-width){
            xpos = 0;
        }
        if (xpos < 0){
            xpos = 1200-width;
        }
    }
    public void food(){
        width = width + 10;
        height = height + 10;
    }
}






