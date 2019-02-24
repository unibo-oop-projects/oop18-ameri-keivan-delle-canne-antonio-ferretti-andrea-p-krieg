package model;

import java.util.List;
import java.util.LinkedList;

import model.player.Player;

/**
 * Handles the turns of the current game.
 */
public class TurnManagerImpl implements TurnManager {

    private final List<Player> inGamePlayers;
    private Player actualTurnPlayer;
    
    /**
     * 
     * @param players the list of players selected at the starting menu.
     */
    public TurnManagerImpl(final List<Player> players) {
        this.inGamePlayers = players;
        this.inGamePlayers.sort((x, y) -> x.getId() - y.getId());
        this.actualTurnPlayer = this.inGamePlayers.get(0);
    }
    
    @Override
    public boolean isWinner(final Player player) {
        //return this.actualTurnPlayer.getObjective().isCompleted(actualGameMap, player);
        // TODO check how to link the actualGameMap
        return false;
    }
    
    private void startTurn() {
        final Player nextPlayer = this.inGamePlayers.get(this.inGamePlayers.indexOf(this.actualTurnPlayer) + 1 % (this.inGamePlayers.size() - 1));
        this.actualTurnPlayer = nextPlayer;
    }

    @Override
    public void nextTurn() {
        if (this.isWinner(this.actualTurnPlayer)) {
            // TODO end game
        } else {
            this.startTurn();
        }
    }

    @Override
    public Player getTurnPlayer() {
        final Player returnPlayer = this.actualTurnPlayer;
        return returnPlayer;
    }

}
