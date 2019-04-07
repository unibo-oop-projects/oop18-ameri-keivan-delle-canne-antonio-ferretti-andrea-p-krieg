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

    // ------------------------------------------------------------------------------

    Player getCurrentPlayer();

    String getPlayerInfo();
}
