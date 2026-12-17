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
    public boolean isPushingFish;
    public boolean isPushingEagle;
    public int trueXPos;
    public int trueYPos;
    public int topy;
    public int bottomy;
    public int rightx;
    public int leftx;
    public int health; // the whale's health - dies when reaching zero

    public whale(int pXpos, int pYpos) { // constructor assigning variables to whales
        xpos = pXpos;
        ypos = pYpos;
        dx = ((int)(Math.random()*10))+5; // random dx and dy between 5 and 15
        dy = ((int)(Math.random()*10))+5;
        width = 250; // width and height of the whale pbg
        height = 120;
        isAlive = true;
        trueXPos = xpos+width/2; // true x/ypos is to the center of the png - not actually used for anything
        trueYPos = ypos+height/2;
        topy = ypos; // the y coordinate of the top of the whale
        bottomy = ypos + height; // y coordinate of bottom of whale
        rightx = xpos + width; // x coordinate of the right side
        leftx = xpos; // x coordinate of the left
        health = 5; // whale's health starts at this value
    }

    public void move() { // moves the whale by dx and dy
        xpos = xpos + dx;
        ypos = ypos + dy;
        topy = ypos; // updating positions of variables related to x/ypos - these are used later for bouncing between characters
        bottomy = ypos + height;
        rightx = xpos + width;
        leftx = xpos;
        bounce();
        if (isAlive == true){
            hitbox = new Rectangle(xpos, ypos, width, height); // updating hitbox after moving
        }
    }

    public void bounce(){ // method that makes the whale bounce off the sides
        if(xpos > 1200-width){ // checks for right boundary
            dx = -1 * dx; // invert dx to make the whale turn horizontally when hitting a wall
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






