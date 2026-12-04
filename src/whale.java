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

    public whale(int pXpos, int pYpos) {
        xpos = pXpos;
        ypos = pYpos;
        dx = 10;
        dy = 10;
        width = 300;
        height = 150;
        isAlive = true;

    } // constructor

    public void move() {
        xpos = xpos + dx;
        ypos = ypos + dy;
    }

    public void push(){

    }
}






