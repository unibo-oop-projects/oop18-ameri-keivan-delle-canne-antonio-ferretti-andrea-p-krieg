package controller;

import java.util.List;

import model.GameRules;
import model.ModelController;
import model.player.Player;
import util.Coordinates;

/**
 * Synchronizes the ViewController and the ModelCOntroller and gives them
 * orders.
 */
public interface MainController {

    /**
     * Starts the application.
     */
    void startGame();

    /**
     * Sets the game rules based on the ones selected.
     * 
     * @param gameRules the rules
     */
    void setRules(GameRules gameRules);

    /**
     * Sets the game players based on the selection of the user.
     * 
     * @param gamePlayers The players concurring in the game
     */
    void setPlayers(List<Player> gamePlayers);

    /**
     * @param unitLevel is the level of the unit to create.
     */
    void createUnit(int unitLevel);

    /**
     * Handle the hit on a cell done by the User.
     * 
     * @param cords The cords in which the user hit
     */
    void cellHit(Coordinates cords);

    /**
     * Observe whenever someone calls the update in reaction at some graphical
     * change to be made.
     */
    void update();

}
