import java.awt.*;

public class shrimp {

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

    public shrimp(int pXpos, int pYpos, int pdx, int pdy) {
        xpos = pXpos;
        ypos = pYpos;
        dx = (int)(Math.random()*9)+1; // random dx and dy between 1 and 10 - slower than other animals
        dy = -((int)(Math.random()*9))+1;
        width = 40; // width and height of png
        height = 40;
        isAlive = true;
        trueXPos = xpos+width/2; // true x/ypos is to the center of the png - not actually used for anything
        trueYPos = ypos+height/2;
    } // constructor

    public void move() {// moves the shrimp by dx and dy
        bounce();
        xpos = xpos + dx;
        ypos = ypos + dy;
        hitbox = new Rectangle(xpos, ypos, width, height);// updating hitbox after moving
    }

    public void bounce(){ // method that makes the shrimp bounce off the sides
        if(xpos > 1200-width){ // checks for right boundary
            dx = -1 * dx; // invert dx to make the shrimp turn horizontally when hitting a wall
        }
        if(ypos > 800-height){ // checks for bottom boundary
            dy = -1 * dy; // invert dy to turn vertically when hitting roof/floor
        }
        if(xpos < 0){ // checks for left
            dx = -1 * dx;
        }
        if(ypos < 250){ // checks for right
            dy = -1 * dy;
        }
    }
}






