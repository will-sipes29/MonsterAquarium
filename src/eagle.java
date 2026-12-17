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
    public int topy;
    public int bottomy;
    public int rightx;
    public int leftx;

    public eagle(int pXpos, int pYpos) {
        xpos = pXpos;
        ypos = pYpos;
        dx = 20;
        dy = 25;
        width = 120;
        height = 100;
        isAlive = true;
        trueXPos = xpos+width/2; // true x/ypos is to the center of the png - not actually used for anything
        trueYPos = ypos+height/2;
        topy = ypos; // the y coordinate of the top of the whale
        bottomy = ypos + height; // y coordinate of bottom of whale
        rightx = xpos + width; // x coordinate of the right side
        leftx = xpos; // x coordinate of the left
    } // constructor

    public void move() {
        xpos = xpos + dx;
        ypos = ypos + dy;
        topy = ypos; // updating positions of variables related to x/ypos - these are used later for bouncing between characters
        bottomy = ypos + height;
        rightx = xpos + width;
        leftx = xpos;
        swoop();
        hitbox = new Rectangle(xpos, ypos, width, height);
    }

    public void swoop(){ // gradually decreases dy to create a swooping parabola motion
        dy = dy-1; // dy is decreased by 1 for each loop of move
        if(ypos < 0){ // dy resets to starting value to restart parabolic movement
            dy = 25;
        }
        if(xpos > 1200-width){ // when the eagle hits the walls dx inverts to send it back the other way
            dx = -1 * dx;
        }
        if(xpos < 0){
            dx = -1 * dx;
        }
    }
}






