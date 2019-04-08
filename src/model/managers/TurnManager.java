package model.managers;

import java.util.Optional;

import model.player.Player;

/**
 * Handle the turns of the match.
 */
public interface TurnManager {

    /**
     * Initiate a new turn for the next player.
     */
    void nextTurn();

    /**
     * @return the winner player if it has win
     */
    Optional<Player> getWinner();

    /**
     * @return the player actually going through his turn
     */
    Player getTurnPlayer();

    /**
     * @param player the player that has lost
     */
    void removePlayer(Player player);

}
