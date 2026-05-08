// Authors: Salaha Mukhtar and Maheera Amir
// Date: January 19, 2024
// Program Name: Slap Jack
// Program Description: This program is a 2-player card game with multiple difficulty levels called Slap Jack. The players press 
// their assigned buttons (Player 1: "q" / Player 2: "p") to slap the jack and score a point. If a player slaps the wrong card, 
// they will lose a point. The first player to reach 5 points will win the game. 

// The LevelsPanel class represents the panel where the player can choose the game difficulty level.
// It provides options for easy, medium, and hard levels.

// Sources Used Throughout Class
// No code was directly taken from sources, they were used to guide us.
// Making graphics smoother using anti-aliasing: https://docs.oracle.com/javase%2Ftutorial%2F/2d/advanced/quality.html 

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class LevelsPanel extends JPanel {

	public Thread gameThread;
	public Image image;
	public Graphics graphics;
	public GameFrame gameFrame;

	// Constructor for the LevelsPanel class.
	// Initializes the panel with the provided GameFrame and sets up mouse click
	// listeners.
	public LevelsPanel(GameFrame gameFrame) {

		this.gameFrame = gameFrame;
		this.setPreferredSize(new Dimension(gameFrame.GAME_WIDTH, gameFrame.GAME_HEIGHT));
		this.setFocusable(true); // Makes everything in this class appear on the screen.
		this.addMouseListener(new MouseAdapter() {

			public void mouseClicked(MouseEvent e) {
				optionPressed(e);
			}
		});
	}

	// Resource - Making graphics smoother using anti-aliasing: https://docs.oracle.com/javase%2Ftutorial%2F/2d/advanced/quality.html 

	public void paint(Graphics g) {

		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;

		// Enable anti-aliasing.
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		draw(g);// Calling draw method.

		// Draw mini icons on to the screen.
		gameFrame.miniDeckImageIcon().paintIcon(this, g2d, 332, 10);
		gameFrame.miniCardImageIcon1().paintIcon(this, g2d, 35, 210);
		gameFrame.miniCardImageIcon1().paintIcon(this, g2d, 635, 210);
	}

	// Call the draw method to draw objects onto the screen.
	public void draw(Graphics g) {

		// Display title.
		g.setColor(Color.black);
		g.setFont(new Font("Arial", Font.BOLD, 40));
		String startMsg = "Slap Jack";
		int startMsgWidth = g.getFontMetrics().stringWidth(startMsg);
		g.drawString(startMsg, (gameFrame.GAME_WIDTH - startMsgWidth) / 2, 150);

		// Easy level.
		g.setColor(Color.red);
		g.fillRect(200, 180, gameFrame.GAME_WIDTH / 2, gameFrame.GAME_HEIGHT / 10);
		g.setColor(Color.white);
		g.setFont(new Font("Arial", Font.BOLD, 20));
		g.drawString("Easy Level", 345, 215);

		// Medium level.
		g.setColor(Color.black);
		g.fillRect(200, 250, gameFrame.GAME_WIDTH / 2, gameFrame.GAME_HEIGHT / 10);
		g.setColor(Color.white);
		g.setFont(new Font("Arial", Font.BOLD, 20));
		g.drawString("Medium Level", 335, 285);

		// Hard level.
		g.setColor(Color.red);
		g.fillRect(200, 320, gameFrame.GAME_WIDTH / 2, gameFrame.GAME_HEIGHT / 10);
		g.setColor(Color.white);
		g.setFont(new Font("Arial", Font.BOLD, 20));
		g.drawString("Hard Level", 350, 355);
	}

	public void optionPressed(MouseEvent e) {

		int mouseX = e.getX();
		int mouseY = e.getY();

		// Check if the mouse click is within the bounds of the "Easy Level" button.
		if (mouseX >= 200 && mouseX <= 600 && mouseY >= 180 && mouseY <= 240) {
			// Opens the game panel for easy game.
			gameFrame.switchToGamePanel(1);
		}

		// Check if the mouse click is within the bounds of the "Medium Level" button
		else if (mouseX >= 200 && mouseX <= 600 && mouseY >= 250 && mouseY <= 310) {
			// Opens the game panel for medium game.
			gameFrame.switchToGamePanel(2);
		}

		// Check if the mouse click is within the bounds of the "Hard Level" button
		else if (mouseX >= 200 && mouseX <= 600 && mouseY >= 320 && mouseY <= 380) {
			// Opens the game panel for hard game.
			gameFrame.switchToGamePanel(3);
		}
	}
}
