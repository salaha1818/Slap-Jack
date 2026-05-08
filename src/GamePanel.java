// Authors: Salaha Mukhtar and Maheera Amir
// Date: January 19, 2024
// Program Name: Slap Jack
// Program Description: This program is a 2-player card game with multiple difficulty levels called Slap Jack. The players press 
// their assigned buttons (Player 1: "q" / Player 2: "p") to slap the jack and score a point. If a player slaps the wrong card, 
// they will lose a point. The first player to reach 5 points will win the game. 

// GamePanel class represents the main game play panel for the Slap Jack game.
// It handles player actions, card generation, points and visual rendering of the game.

// Sources Used Throughout Class
// No code was directly taken from sources, they were used to guide us.
// Import of Images Source: https://www.youtube.com/watch?app=desktop&v=ntirmRhy6Fw
// Making graphics smoother  using anti-aliasing: https://docs.oracle.com/javase%2Ftutorial%2F/2d/advanced/quality.html 
// Using timer source (Used throughout program): https://www.google.com/search?q=how+to+use+a+timer+on+java+GUI&source=lmns&tbm=vid&bih=583&biw=638&rlz=1C1CHBF_enCA1049CA1049&hl=en&sa=X&ved=2ahUKEwjhm_Ld--qDAxUpBmIAHQWdBXQQ0pQJKAF6BAgBEAQ#fpstate=ive&vld=cid:7535584f,vid:LRzf2JChudM,st:0 

import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import javax.swing.Timer;
import java.util.Random;


public class GamePanel extends JPanel implements Runnable {
    
    // Initializing variables.
	int player1 = 4;
    int player2 = 0;
    int gameLevel ;
    int timer;
    
    private String currentCard;
    private Thread gameThread;
    private Timer cardTimer;

    private ImageIcon bottomLeftImageIcon;
    private ImageIcon bottomRightImageIcon;
    
    boolean shouldPrintHandLeft = false;
    boolean shouldPrintHandRight = false;
    boolean cardProcessed = true;

    // Setting deck values in arrays
    private String[] ranks = {"two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "jack", "queen", "king", "ace"};
    private String[] suits = {"hearts", "diamonds", "clubs", "spades"};
    
    // Creating a 2D array of the 52 cards.
    private String[] deck = new String[52];
    
    // Reference to the GameFrame instance.
    GameFrame gameFrame;

    // Resource - Using timer source: https://www.google.com/search?q=how+to+use+a+timer+on+java+GUI&source=lmns&tbm=vid&bih=583&biw=638&rlz=1C1CHBF_enCA1049CA1049&hl=en&sa=X&ved=2ahUKEwjhm_Ld--qDAxUpBmIAHQWdBXQQ0pQJKAF6BAgBEAQ#fpstate=ive&vld=cid:7535584f,vid:LRzf2JChudM,st:0 

    // Constructor for the GamePanel class. Initializes properties, sets up key
	// bindings, and starts the game.
    public GamePanel(GameFrame gameFrame) {
		// Initialization
    	this.gameFrame = gameFrame;
        this.setPreferredSize(new Dimension(gameFrame.GAME_WIDTH, gameFrame.GAME_HEIGHT));
        this.setFocusable(true);

		// Initialize key bindings for player actions.
        initializeKeyBindings();
        
		// Start the game and initialize the deck
        run();
        initializeDeck();
        
		// Generate an initial random card
        generateRandomCard(); 

        // Create and start the timer to generate a random card every time the timer runs out.
        cardTimer = new Timer(timer, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateRandomCard();
            }
        });
        cardTimer.start();

        // Load images for the bottom left and bottom right positions.
        bottomLeftImageIcon = cardBackImageIcon();
        bottomRightImageIcon = cardBackImageIcon();
    }

    //Resources 
    // - StackOverflow: how to use key bindings instead of key listener.
    // https://stackoverflow.com/questions/22741215/how-to-use-key-bindings-instead-of-key-listeners
    // Youtube tutorial for key bindings usage: https://www.youtube.com/watch?v=IyfB0u9g2x0
    
    
    // Initializes key bindings for player actions.
	// Binds the "Q" key to handlePlayer1Action and the "P" key to handlePlayer2Action.
    public void initializeKeyBindings() {
    	
        // New key binding for the "Q" key for Player 1.
        AbstractAction qAction = new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleQKey();
            }
        };

	    // Map the "Q" key to the Q action in the focused window.
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_Q, 0), "Q");
        getActionMap().put("Q", qAction);

        // New key binding for the "P" key for Player 2.
        AbstractAction pAction = new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handlePKey();
            }
        };

	    // Map the "P" key to the P action in the focused window.
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_P, 0), "P");
        getActionMap().put("P", pAction);
    }

    // Sorts the card suits and ranks into a 2D array to create a deck.
    public void initializeDeck() {
        int index = 0;
        for (String suit : suits) {
            for (String rank : ranks) {
                deck[index++] = rank + " of " + suit;
            }
        }
    }

    // Handles the "Q" key press for Player 1.
	// Updates Player 1's score based on the game logic and triggers the generation of a new card.
	// Sets the boolean to indicate that the slap hand image should be displayed.
    public void handleQKey() {
        player1 = handlePlayerAction(player1, "Player 1", "Q");
        shouldPrintHandLeft = true;
    }
    
    // Handles the "P" key press for Player 2.
  	// Updates Player 2's score based on the game logic and triggers the generation of a new card.
  	// Sets the boolean to indicate that the slap hand image should be displayed.
    public void handlePKey() {
        player2 = handlePlayerAction(player2, "Player 2", "P");
        shouldPrintHandRight = true;
    }

    // Handles the common logic for player actions.
	// Determines the effect of the current card on the player's score, generates a new card, and prints the score.
	// Checks for a winning condition and triggers the end game if met.
    public int handlePlayerAction(int playerScore, String playerName, String key) {
        if (cardProcessed) { // Check if the card has already been processed.
            if (currentCard.contains("jack")) {  
            	// Increasing player score by one, each time the jack is slapped and generating a new card right away.
                playerScore += 1; 
                generateRandomCard();
            } else if (playerScore > 0) {
            	// Decreasing player score by one, each time the wrong card is slapped.
                playerScore -= 1;
                generateRandomCard();
            } else if (playerScore == 0) {
            	// Ensuring that the score doesn't go below 0.
                generateRandomCard();
            }
            
            // Check for winning condition.
            if (playerScore == 5) {
            	gameFrame.switchToEndGame(playerName);
            }

            cardProcessed = false; // Set the boolean to indicate that the card has been processed.

            // Restart the timer after handling the player action.
            cardTimer.restart();
        }
        return playerScore;
    }
   
    // Generates a random card from the 52 card deck.
	// Stops the card generation timer if the current card is a jack.
	// Calls the handlePlayerAction method for Player 1 if the card has not been processed.
	// Repaints the panel to display the new card.
    public void generateRandomCard() {
        int randomIndex = new Random().nextInt(deck.length);
        currentCard = deck[randomIndex];
        
        // Stops timer if the card is a jack.
        if (currentCard.contains("jack")) {
            cardTimer.stop();
        }

        // Check if the card has already been processed.
        if (!cardProcessed) {
            if (currentCard.contains("jack")) {
                handlePlayerAction(player1, "Player 1", "Q"); // Process the player 1 action.
                handlePlayerAction(player2, "Player 2", "P"); // Process the player 2 action.
            }

            cardProcessed = true; // Set the boolean to indicate that the card has been processed.
        }

        repaint();
    }
    
    // Paints the game panel, including card images, slap hand icons, player scores, and score labels.
	// Enables anti-aliasing for smoother graphics.
    public void paint(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Enable anti-aliasing.
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        draw(g); // Calling draw method.
        
	    // Print slap hand icons if booleans are set true.
        if (shouldPrintHandRight) {
        	paintHand(g, 530, 70);
        	shouldPrintHandRight = false;
        }
        
        if (shouldPrintHandLeft) {
        	paintHand(g, 175, 70);
        	shouldPrintHandLeft = false;
        }

        // Draw the card image using the getCardImageIcon method.
        ImageIcon cardImageIcon = getCardImageIcon();
        cardImageIcon.paintIcon(this, g2d, 270, 120);
        
        // Draw the bottom left image
        bottomLeftImageIcon.paintIcon(this, g2d, 10, 200);
        
        // Draw the bottom right image
        bottomRightImageIcon.paintIcon(this, g2d, 535, 200);
    }
    
    // Paints the slap hand icon at the specified position and sets up a timer for animation.
	// Enables anti-aliasing for smoother graphics.
    public void paintHand(Graphics g, int x, int y) {
    	
    	Timer handTimer;
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Enable anti-aliasing.
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        draw(g); // Calling draw method.
        slapHandImageIcon().paintIcon(this, g2d, x, y);
        
        // Setup a timer for hand animation.
        handTimer = new Timer(timer, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	repaint();
            }
        });
        handTimer.start();     
    }
    
    // Resource - Youtube video for importing images: https://www.youtube.com/watch?v=QiLeau29fOQ
    
    // Retrieves the ImageIcon for the current card based on its file name.
	// The card image files are located in the "playing Cards" directory.
    public ImageIcon getCardImageIcon() {
        String resourcePath = "playing Cards/" + currentCard.split(" ")[0] + "-of-" + currentCard.split(" ")[2] + ".png";
        java.net.URL imageURL = getClass().getResource(resourcePath);
        
            return new ImageIcon(imageURL);      
    }

    // Retrieves the ImageIcon for the card back image.
    public ImageIcon cardBackImageIcon() {
        String cardBackImagePath = "card-deck.png"; 
        java.net.URL imageURL = getClass().getResource(cardBackImagePath);
        
            return new ImageIcon(imageURL);        
    }
    
    // Retrieves the ImageIcon for the slap hand image.
    public ImageIcon slapHandImageIcon() {
        String slapHandImagePath = "slap-hand.png"; 
        java.net.URL imageURL = getClass().getResource(slapHandImagePath);
        
            return new ImageIcon(imageURL);      
    }

    // Draws player scores and score labels on the game panel.
   	// Uses different font sizes and colors for better visuals.
    public void draw(Graphics g) {
    	
    	// Score label.
        g.setFont(new Font("Serif", Font.BOLD, 36));
        g.setColor(Color.BLACK);
        g.drawString("- SCORE -", 313, 40);
        
    	// Player 1 score display.
    	g.setFont(new Font("Serif", Font.BOLD, 30));
        g.setColor(Color.BLACK);
        g.drawString("Player 1: " + player1, 10, 30);

    	// Player 2 score display.
        g.setFont(new Font("Serif", Font.BOLD, 30));
        g.setColor(Color.BLACK);
        g.drawString("Player 2: " + player2, 650, 30);       
    }

    // Starts the game thread and requests focus for better input handling.
    @Override
    public void run() {
    	if (gameThread == null) {
            gameThread = new Thread(this);
            gameThread.start();
        }
        requestFocusInWindow();    }

    // Finalizes the object and stops the cardTimer when the object is garbage-collected.
	// Overrides the finalize method of the Object class.
    @Override
    public void finalize() throws Throwable {
        super.finalize();
        cardTimer.stop();
    }
    
    // Sets the game level and adjusts the timer speed accordingly.
    public void setLevel(int level) {
    	speed(level);
        // Create and start the timer to generate a random card.
        cardTimer = new Timer(timer, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateRandomCard();
            }
        });
        cardTimer.start();
    }
    
    // Sets the timer speed based on the game level.
    public void speed(int level) {
    	if (level == 1) {
    		timer = 1800;
    	}
    	else if (level == 2 ) {
    		timer = 1200;
    	}
    	else if (level == 3 ) {
    		timer = 800;
    	}
    }
    
	// Resets the player scores to zero.
    public void resetPoints() {
    	player1 = 0;
    	player2 = 0;
    }
}