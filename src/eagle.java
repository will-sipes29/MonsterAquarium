import java.awt.*;

public class eagle {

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

    public eagle(int pXpos, int pYpos) {
        xpos = pXpos;
        ypos = pYpos;
        dx = 20;
        dy = 28;
        width = 120;
        height = 100;
        isAlive = true;
        trueXPos = xpos+width/2;
        trueYPos = ypos+height/2;
    } // constructor

    public void move() {
        xpos = xpos + dx;
        ypos = ypos + dy;
        swoop();
        hitbox = new Rectangle(xpos, ypos, width, height);
    }

    public void swoop(){
        dy = dy-1;
        if(ypos < 0){
            dy = 28;
        }
        if(xpos > 1200-width){
            dx = -1 * dx;
        }
        if(xpos < 0){
            dx = -1 * dx;
        }
    }
}






