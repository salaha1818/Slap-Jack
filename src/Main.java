// Authors: Salaha Mukhtar and Maheera Amir
// Date: January 19, 2024
// Program Name: Slap Jack
// Program Description: This program is a 2-player card game with multiple difficulty levels called Slap Jack. The players press 
// their assigned buttons (Player 1: "q" / Player 2: "p") to slap the jack and score a point. If a player slaps the wrong card, 
// they will lose a point. The first player to reach 5 points will win the game. 

// Main class: Runs the entire program by initializing the game frame and includes the music that is played throughout the entire game.

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class Main {

	public static void main(String[] args) throws UnsupportedAudioFileException, IOException, LineUnavailableException {

		// Create a File object representing the audio file.
		File audioFile = new File("src/music.wav");

		// Get an AudioInputStream from the audio file.
		AudioInputStream stream = AudioSystem.getAudioInputStream(audioFile);

		// Create a Clip to play the audio.
		Clip audioClip = AudioSystem.getClip();

		// Open the Clip with the audio stream.
		audioClip.open(stream);

		// Set the audio clip to loop continuously.
		audioClip.loop(Clip.LOOP_CONTINUOUSLY);

		// Start playing the audio.
		audioClip.start();

		// Creates a new instance of game frame and initializes it. 
		new GameFrame();
	}
}