package model;

import model.player.Player;

/**
 * commands regarding the turn management.
 */
public interface TurnManagementCommands {
    /**
     * Initiate a new turn changing the current player.
     */
    void nextTurn();

    void endGame(Player winner);
    
    /**
     * Resets the current game and starts from the first menu back again.
     */
    void exitGame();

    // ------------------------------------------------------------------------------

    Player getCurrentPlayer();

    String getPlayerInfo();
}
