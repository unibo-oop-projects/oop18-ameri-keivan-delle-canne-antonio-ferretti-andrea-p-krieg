package controller;

import java.util.List;

import model.GameRules;
import model.player.Player;
import util.Coordinates;

/**
 * Syncs the ViewController and the ModelCOntroller and gives them orders.
 */
public interface MainController {

    /**
     * starts the application only function that needs to be called from the main.
     * method.
     */
    public void startGame();

    /**
     * sets the game players, if not set default.
     * 
     * @param gameRules the rules
     */
    public void setRules(GameRules gameRules);

    /**
     * sets the game rules, if not set default.
     * 
     * @param gamePlayers
     */
    public void setPlayers(List<Player> gamePlayers);

    /**
     * called when the user hits a cell.
     */
    public void cellHit(Coordinates cords);
}
