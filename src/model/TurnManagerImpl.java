package model;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.LinkedList;

import model.map.GameMap;
import model.objects.unit.Unit;
import model.player.Player;
import util.Coordinates;

/**
 * Handles the turns of the current game.
 */
public class TurnManagerImpl implements TurnManager {

    private final List<Player> inGamePlayers;
    private Player actualTurnPlayer;
    private final GameMap actualGameMap;
    
    /**
     * 
     * @param players the list of players selected at the starting menu
     * 
     * @param map the map of the game
     */
    public TurnManagerImpl(final List<Player> players, final GameMap map) {
        this.inGamePlayers = players;
        this.inGamePlayers.sort((x, y) -> x.getId() - y.getId());
        this.actualTurnPlayer = this.inGamePlayers.get(0);
        this.actualGameMap = map;
    }
    
    @Override
    public boolean isWinner(final Player player) {
        return this.actualTurnPlayer.getObjective().isCompleted(this.actualGameMap, player);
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
