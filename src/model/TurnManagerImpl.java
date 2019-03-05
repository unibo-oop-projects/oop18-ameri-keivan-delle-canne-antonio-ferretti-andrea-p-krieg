package model;

import java.util.Iterator;
import java.util.List;

import model.map.GameMap;
import model.player.Player;

/**
 * Handles the turns of the current game.
 */
public class TurnManagerImpl implements TurnManager {

    private final List<Player> inGamePlayers;
    private Player actualTurnPlayer;
    private final GameMap actualGameMap;
    private Iterator<Player> playerIterator;

    /**
     * 
     * @param players the list of players selected at the starting menu
     * 
     * @param map     the map of the game
     */
    public TurnManagerImpl(final List<Player> players, final GameMap map) {
        this.inGamePlayers = players;
        this.inGamePlayers.sort((x, y) -> x.getId() - y.getId());
        this.actualGameMap = map;
        this.playerIterator = this.inGamePlayers.iterator();
        this.actualTurnPlayer = this.playerIterator.next();
    }

    @Override
    public boolean isWinner(final Player player) {
        return this.actualTurnPlayer.getObjective().isCompleted(this.actualGameMap, player);
    }

    private void startTurn() {
        if (this.playerIterator.hasNext()) {
            this.actualTurnPlayer = this.playerIterator.next();
        } else {
            this.playerIterator = this.inGamePlayers.iterator();
            this.actualTurnPlayer = this.playerIterator.next();
        }
        this.actualTurnPlayer.addResource();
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
