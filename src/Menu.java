// Authors: Salaha Mukhtar and Maheera Amir
// Date: January 19, 2024
// Program Name: Slap Jack
// Program Description: This program is a 2-player card game with multiple difficulty levels called Slap Jack. The players press 
// their assigned buttons (Player 1: "q" / Player 2: "p") to slap the jack and score a point. If a player slaps the wrong card, 
// they will lose a point. The first player to reach 5 points will win the game. 

// Menu Class: Represents the main menu panel for the Slap Jack game. It provides options to start 
// the game, view instructions, and quit the game.

// Sources Used Throughout Class
// No code was directly taken from sources, they were used to guide us.
// Making graphics smoother using anti-aliasing: https://docs.oracle.com/javase%2Ftutorial%2F/2d/advanced/quality.html 

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class Menu extends JPanel {

	// Thread for game execution. 
	public Thread gameThread;
	
	// Image and graphics objects for drawing.
	public Image image;
	public Graphics graphics;

	// Reference to the GameFrame for panel switching.
	private GameFrame gameFrame;

	// Variable to indicate when to show or hide instructions.
	private boolean showInstructions = false;


	// Constructor for the Menu class
	// Sets up the initial properties of the menu panel, such as size and focus.
	// Attaches a mouse listener to handle user input.
	// References to the main GameFrame for panel switching.

	public Menu(GameFrame gameFrame) {
	
		this.setPreferredSize(new Dimension(gameFrame.GAME_WIDTH, gameFrame.GAME_HEIGHT));
		this.setFocusable(true); // Make everything in this class appear on the screen
		this.gameFrame = gameFrame;
	
    // Add mouse listener to handle button clicks.
	this.addMouseListener(new MouseAdapter() {
		
	public void mouseClicked(MouseEvent e) {
	optionPressed(e);
	}
	});

	}
	
	// Resource - Making graphics smoother using anti-aliasing: https://docs.oracle.com/javase%2Ftutorial%2F/2d/advanced/quality.html 

	// Overrides the paint method to draw the menu components.
    // Utilizes anti-aliasing for smoother graphics.
	public void paint(Graphics g) {
	super.paintComponent(g);
	Graphics2D g2d = (Graphics2D) g;

	// Enable anti-aliasing.
	g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

	// Calling draw method.
	draw(g);

    // Draw instructions if the boolean is set to true.
	if(showInstructions) {
	instructions(g);
	}

	// Make the mini card images appear on screen using the method created in GameFrame.
	gameFrame.miniDeckImageIcon().paintIcon(this, g2d, 332, 10);
	
	gameFrame.miniCardImageIcon2().paintIcon(this, g2d, 35, 210);
	
	gameFrame.miniCardImageIcon2().paintIcon(this, g2d, 635, 210);

	}
    
	// The draw method will draw everything on to the screen. 
	public void draw(Graphics g) {

	// Setting the title of the game. 
	g.setColor(Color.red);
	g.setFont(new Font("Arial", Font.BOLD, 40));
	String startMsg = "Slap Jack";
	int startMsgWidth = g.getFontMetrics().stringWidth(startMsg);
	g.drawString(startMsg, (gameFrame.GAME_WIDTH - startMsgWidth) / 2, 150);

	// Setting "start game" button on screen.
	g.setColor(Color.black);
	g.fillRect(200, 180, gameFrame.GAME_WIDTH / 2, gameFrame.GAME_HEIGHT / 10);
	g.setColor(Color.white);
	g.setFont(new Font("Arial", Font.BOLD, 20));
	g.drawString("Start Game", 345, 215);

	// Setting "how to play" button on screen.
	g.setColor(Color.red);
	g.fillRect(200, 250, gameFrame.GAME_WIDTH / 2, gameFrame.GAME_HEIGHT / 10);
	g.setColor(Color.white);
	g.setFont(new Font("Arial", Font.BOLD, 20));
	g.drawString("How To Play", 340, 285);

	// Setting "Quit" button on screen.
	g.setColor(Color.black);
	g.fillRect(200, 320, gameFrame.GAME_WIDTH / 2, gameFrame.GAME_HEIGHT / 10);
	g.setColor(Color.white);
	g.setFont(new Font("Arial", Font.BOLD, 20));
	g.drawString("Quit", 376, 355);
	}

	//Handles mouse clicks on the menu options and performs actions based on the clicked option.
	public void optionPressed(MouseEvent e) {
	    
		// Getting x and y coordinates of the mouse.
		int mouseX = e.getX();
	    int mouseY = e.getY();

	    // Check if the mouse click is within the bounds of the "Start Game" button.
	    if (mouseX >= 200 && mouseX <= 600 && mouseY >= 180 && mouseY <= 240) {
	        // Switches to levels panel if button is pressed.
	        gameFrame.switchToLevelsPanel();
	    }

	    // Check if the mouse click is within the bounds of the "How To Play" button.
	    else if (mouseX >= 200 && mouseX <= 600 && mouseY >= 250 && mouseY <= 310) {
	        // Opens up instruction pop-up if button is pressed.
	        showInstructions = true;
	        repaint();
	    }

	    // Check if the mouse click is within the bounds of the "Quit" button.
	    else if (mouseX >= 200 && mouseX <= 600 && mouseY >= 320 && mouseY <= 380) {
	        // Closes the game if button is pressed.
	        System.exit(0);
	    }

	    // Check if the mouse click is within the bounds of the close button in instructions.
	    else if (showInstructions && mouseX >= 595 && mouseX <= 595 + 270 / 8 && mouseY >= 58 && mouseY <= 58 + 400 / 12) {
	        // Close button clicked.
	        closeInstructions();
	    }
	}

	// Creates instruction pop-up on screen. 
	public void instructions(Graphics g) {

	g.setColor(Color.black);
	g.fillRect(165, 50, 470, 400 );
	g.setColor(Color.white);
	g.setFont(new Font("Arial", Font.BOLD, 20));
	String instrucMsg = "How To Play";
	g.drawString(instrucMsg, 340, 130);

	// Game instructions.
	g.setFont(new Font("Arial", Font.BOLD, 17));
	g.drawString("1. Objective of the game is for players to slap ", 195, 170);
	g.drawString("    the jack the fastest in order to score a point.", 195, 195);
	g.drawString("2. Which ever player collects 5 points is the final", 195, 220);
	g.drawString("    winner.", 195, 240);
	g.drawString("3. Cards are flipped automatically by the program", 195, 260);
	g.drawString("4. Multiple difficulty levels where cards flip faster.", 195, 285);
	g.drawString("5. 'Slapping wrong card results in decrease of points", 195, 310);
	g.drawString("   Player 1 Controls:", 195, 400);
	g.drawString("    Press 'Q' to slap", 195, 420);
	g.drawString("   Player 2 Controls:", 420, 400);
	g.drawString("    Press 'P' to slap", 420, 420);

    // Draw close button (X) at the top right corner.
    g.setColor(Color.red);
    g.fillRect(595,58,270/8,400/12);
    g.setColor(Color.white);
    g.setFont(new Font("Arial", Font.BOLD, 20));
    g.drawString("X", 605,82);

}
    // Closes the instructions and hides them from the menu panel.
	public void closeInstructions() {
	showInstructions = false;
	repaint(); // Repaints screen to hide the instructions.

	}
}