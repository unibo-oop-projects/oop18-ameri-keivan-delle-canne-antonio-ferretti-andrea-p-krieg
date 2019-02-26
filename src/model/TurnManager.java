package model;

import model.map.GameMap;
import model.player.Player;
//Private methods end turn and start turn
/**
 * Handle the turns of the match.
 */
public interface TurnManager {
    /**
     * At the end of each turn a player wins if he completed his objective, this
     * method watches the map and the player status to check if he won.
     * 
     * @param player the player to check victory
     * 
     * @return whether the player won the game
     */
    boolean isWinner(Player player);

    /**
     * Initiate a new turn for the next player.
     */
    void nextTurn();

    /**
     * 
     * @return the player actually going through his turn
     */
    Player getTurnPlayer();

}
