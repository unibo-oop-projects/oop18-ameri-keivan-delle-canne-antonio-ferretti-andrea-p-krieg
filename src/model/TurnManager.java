package model;

import model.player.Player;

//Private methods end turn and start turn
/**
 * Handle the turns of the match.
 */
public interface TurnManager {

    /**
     * Initiate a new turn for the next player.
     * 
     * @return whether the current player has won
     */
    boolean nextTurn();

    /**
     * @return the player actually going through his turn
     */
    Player getTurnPlayer();

    /**
     * @param player the player that has lost
     */
    void removePlayer(Player player);

}
