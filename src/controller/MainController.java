package controller;

import java.util.List;

import model.player.Player;
import util.Coordinates;


/**
 * 
 *Syncs the ViewController and the ModelCOntroller and gives them orders
 */
public interface MainController {
	
	/**
	 * starts the application only function that needs to be called from the main method
	 */
	void startApplication();
	
	/**
	 * starts a new game
	 */
	public void startNewGame(List<Player> gamePlayers, GameRules gameRules);
	
	/**
	 * called when the user hits a cell
	 */
	void cellHit(Coordinates cords);
}
