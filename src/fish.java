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
    public int topy;
    public int bottomy;
    public int rightx;
    public int leftx;

    public fish(int pXpos, int pYpos) { // all variables same concept as whale
        xpos = pXpos;
        ypos = pYpos;
        dx = -(((int)(Math.random()*10))+5);
        dy = ((int)(Math.random()*10))+5;
        width = 80;
        height = 60;
        isAlive = true;
        trueXPos = xpos+width/2; // true x/ypos is to the center of the png - not actually used for anything
        trueYPos = ypos+height/2;
        topy = ypos;
        bottomy = ypos + height;
        rightx = xpos + width;
        leftx = xpos;
        hitbox = new Rectangle(xpos, ypos, width, height);
    } // constructor

    public void move() {// same concept as whale
        xpos = xpos + dx;
        ypos = ypos + dy;
        topy = ypos;
        bottomy = ypos + height;
        rightx = xpos + width;
        leftx = xpos;
        wrap();
        bounce();
        if(isAlive == true){ // only update hitbox if the fish is alive
            hitbox = new Rectangle(xpos, ypos, width, height);
        }
    }

    public void bounce(){ // method that makes the fish bounce off the sides
        if(xpos > 1200-width){ // checks for right boundary
            dx = -1 * dx; // invert dx to make the fish turn horizontally when hitting a wall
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

    public void wrap(){ // method that wraps the fish around the sides fo the screen
        if (xpos > 1200-width){ // reset xpos to the left side when hitting the right
            xpos = 0;
        }
        if (xpos < 0){ // reset xpos to the right side when hitting the left
            xpos = 1200-width;
        }
    }
    public void grow(){ // used when eating shrimp to make the fish get larger
        width = width + 10;
        height = height + 10;
    }
}






