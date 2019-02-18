package model;

import model.player.Player;

/**
 * private methods end turn and start turn, if no one won at end turn starts a
 * new turn, know the order of the turns.
 */
public interface TurnManager {
    /**
     * at the end of each turn a player wins if he completed his objective, this
     * function watches the map and the player status to check if he won.
     * 
     * @param player the player to check victory
     * @return whether the player won the game
     */
    boolean isWinner(Player player);

    /**
     * called when a player ends the turn.
     */
    void nextTrun();

    /**
     * 
     * @return the player actually going through his turn
     */
    Player getTurnPlayer();

}
