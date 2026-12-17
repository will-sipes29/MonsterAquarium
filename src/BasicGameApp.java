//Basic Game Application
//Version 2
// Basic Object, Image, Movement
// Astronaut moves to the right.
// Threaded

//K. Chun 8/2018

//*******************************************************************************
//Import Section
//Add Java libraries needed for the game
//import java.awt.Canvas;

//Graphics Libraries
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;

import java.util.ArrayList; // array info from https://www.w3schools.com/java/java_arraylist.asp

//*******************************************************************************
// Class Definition Section

public class BasicGameApp implements Runnable {

   //Variable Definition Section
   //Declare the variables used in the program 
   //You can set their initial values too
   
   //Sets the width and height of the program window
	final int WIDTH = 1200;
	final int HEIGHT = 800;

   //Declare the variables needed for the graphics
	public JFrame frame;
	public Canvas canvas;
    public JPanel panel;
   
	public BufferStrategy bufferStrategy;
	public Image whalePic;
	public Image eaglePic;
	public Image fishPic;
	public Image shrimpPic;
	public Image background;

   //Declare the objects used in the program
   //These are things that are made up of more than one variable type
	public whale whale;
	ArrayList<fish> fishes = new ArrayList<>();
	public eagle eagle;
	public shrimp shrimp1;
	public shrimp shrimp2;

	public int maxFishes = 7;

	// Main method definition
   // This is the code that runs first and automatically
	public static void main(String[] args) {
		BasicGameApp ex = new BasicGameApp();   //creates a new instance of the game
		new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method

	}


   // Constructor Method
   // This has the same name as the class
   // This section is the setup portion of the program
   // Initialize your variables and construct your program objects here.
	public BasicGameApp() {
      
      setUpGraphics();

		background = Toolkit.getDefaultToolkit().getImage("background.png");

		whalePic = Toolkit.getDefaultToolkit().getImage("whale.png");
		whale = new whale(0,450);

		fishPic = Toolkit.getDefaultToolkit().getImage("fish.png");
		fishes.add(new fish(1100,450));

		eaglePic = Toolkit.getDefaultToolkit().getImage("eagle.png");
		eagle = new eagle(0,0);

		shrimpPic = Toolkit.getDefaultToolkit().getImage("shrimp.png");
		shrimp1 = new shrimp(200,400, -(int)(Math.random()*9)+1,(int)(Math.random()*9)+1);
		shrimp2 = new shrimp(1000,400,(int)(Math.random()*9)+1,-(int)(Math.random()*9)+1);

	}// BasicGameApp()

   
//*******************************************************************************
//User Method Section
//
// put your code to do things here.

   // main thread
   // this is the code that plays the game after you set things up
	public void run() {

      //for the moment we will loop things forever.
		while (true) {

         moveThings();  //move all the game objects
         render();  // paint the graphics
         pause(20); // sleep for 10 ms
		}
	}

	public void push(ArrayList<fish> fishes){

		for (fish f: fishes) {

			if (whale.hitbox.intersects(f.hitbox) && whale.isPushingFish == false) {

				whale.isPushingFish = true;

				if (Math.abs(whale.leftx - f.rightx) <= Math.abs(whale.dx) + Math.abs(f.dx)) { //checks for collision left of whale
					whale.dx = whale.dx * -1;
					f.dx = -(f.dx + 1);
				}
				if (Math.abs(whale.rightx - f.leftx) <= Math.abs(whale.dx) + Math.abs(f.dx)) { //checks for collision right of whale
					whale.dx = whale.dx * -1;
					f.dx = -(f.dx + 1);
				}

				if (Math.abs(whale.bottomy - f.topy) <= Math.abs(whale.dy) + Math.abs(f.dy)) { //checks for collision bottom of whale
					whale.dy = whale.dy * -1;
					f.dy = -(f.dy + 1);
				}
				if (Math.abs(whale.topy - f.bottomy) <= Math.abs(whale.dy) + Math.abs(f.dy)) { //checks for collision top of whale
					whale.dy = whale.dy * -1;
					f.dy = -(f.dy + 1);
				}

			}
			if (!whale.hitbox.intersects(f.hitbox)) {
				whale.isPushingFish = false;
			}
		}

		if (whale.hitbox.intersects(eagle.hitbox) && whale.isPushingEagle == false) {

			whale.isPushingEagle = true;
			whale.health = whale.health - 1;
			if(whale.health <= 0){
				whale.isAlive = false;
			}

			if (Math.abs(whale.leftx - eagle.rightx) <= Math.abs(whale.dx) + Math.abs(eagle.dx)) { //checks for collision left of whale
				eagle.dx = eagle.dx * -1;
			}
			if (Math.abs(whale.rightx - eagle.leftx) <= Math.abs(whale.dx) + Math.abs(eagle.dx)) { //checks for collision right of whale
				eagle.dx = eagle.dx * -1;
			}

			if (Math.abs(whale.bottomy - eagle.topy) <= Math.abs(whale.dy) + Math.abs(eagle.dy)) { //checks for collision bottom of whale
				eagle.dy = eagle.dy * -1;
			}
			if (Math.abs(whale.topy - eagle.bottomy) <= Math.abs(whale.dy) + Math.abs(eagle.dy)) { //checks for collision top of whale
				eagle.dy = eagle.dy * -1;
			}
		}
		if (!whale.hitbox.intersects(eagle.hitbox)) {
			whale.isPushingEagle = false;
		}
	}

	public void eat(ArrayList<fish> fishes){

		for (fish f: new ArrayList<>(fishes)) {
			if (eagle.hitbox.intersects(f.hitbox)) {
				fishes.remove(f);
			}
			if (shrimp1.hitbox.intersects(f.hitbox)) {
				shrimp1.xpos = (int) (Math.random() * 800 + 200);
				shrimp1.ypos = (int) (Math.random() * 150 + 350);
				shrimp1.dx = -((int) (Math.random() * 9) + 1);
				shrimp1.dy = (int) (Math.random() * 9) + 1;
				if (fishes.size() <= maxFishes){
					fishes.add(new fish(f.xpos, f.ypos));
				}
			}
			if (shrimp2.hitbox.intersects(f.hitbox)) {
				shrimp2.xpos = (int) (Math.random() * 800 + 200);
				shrimp2.ypos = (int) (Math.random() * 150 + 350);
				shrimp2.dx = (int) (Math.random() * 9) + 1;
				shrimp2.dy = -((int) (Math.random() * 9) + 1);
				f.grow();
				if (fishes.size() <= maxFishes){
					fishes.add(new fish(f.xpos, f.ypos));
				}
			}
		}
	}

	public void moveThings(){
		for (fish f: fishes){
			f.move();
		}
		whale.move();
		eagle.move();
		shrimp1.move();
		shrimp2.move();
		eat(fishes);
		push(fishes);
	}

   //Pauses or sleeps the computer for the amount specified in milliseconds
   public void pause(int time ){
   		//sleep
			try {
				Thread.sleep(time);
			} catch (InterruptedException e) {

			}
   }

   //Graphics setup method
   private void setUpGraphics() {
      frame = new JFrame("Application Template");
   
      panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
      panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
      panel.setLayout(null);   //set the layout
   
      // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
      // and trap input events (Mouse and Keyboard events)
      canvas = new Canvas();  
      canvas.setBounds(0, 0, WIDTH, HEIGHT);
      canvas.setIgnoreRepaint(true);
   
      panel.add(canvas);  // adds the canvas to the panel.
   
      // frame operations
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
      frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
      frame.setResizable(false);   //makes it so the frame cannot be resized
      frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!
      
      // sets up things so the screen displays images nicely.
      canvas.createBufferStrategy(2);
      bufferStrategy = canvas.getBufferStrategy();
      canvas.requestFocus();
      System.out.println("DONE graphic setup");
   
   }

	//paints things on the screen
	private void render() {
		Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
		g.clearRect(0, 0, WIDTH, HEIGHT);

		g.drawImage(background, 0, 0, 1200, 800, null);

		if(whale.isAlive == true){
			g.drawImage(whalePic, whale.xpos, whale.ypos, whale.width, whale.height, null);
			g.drawRect(whale.xpos, whale.ypos, whale.hitbox.width, whale.hitbox.height);
		}

		for (fish f: fishes){
			if(f.isAlive == true){
				g.drawImage(fishPic, f.xpos, f.ypos, f.width, f.height, null);
				g.drawRect(f.xpos, f.ypos, f.hitbox.width, f.hitbox.height);
			}
		}

		g.drawImage(eaglePic, eagle.xpos, eagle.ypos, eagle.width, eagle.height, null);
		g.drawRect(eagle.xpos, eagle.ypos, eagle.hitbox.width, eagle.hitbox.height);

		g.drawImage(shrimpPic, shrimp1.xpos, shrimp1.ypos, shrimp1.width, shrimp1.height, null);
		g.drawRect(shrimp1.xpos, shrimp1.ypos, shrimp1.hitbox.width, shrimp1.hitbox.height);

		g.drawImage(shrimpPic, shrimp2.xpos, shrimp2.ypos, shrimp2.width, shrimp2.height, null);
		g.drawRect(shrimp2.xpos, shrimp2.ypos, shrimp2.hitbox.width, shrimp2.hitbox.height);

		g.dispose();

		bufferStrategy.show();
	}
}