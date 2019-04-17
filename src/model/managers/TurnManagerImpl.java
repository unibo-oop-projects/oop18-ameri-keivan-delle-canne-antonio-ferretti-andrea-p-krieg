package model.managers;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import model.map.ModifiableGameMap;
import model.player.Player;

/**
 * Handles the turns of the current game.
 */
public class TurnManagerImpl implements TurnManager {

    private final List<Player> inGamePlayers;
    private Player actualTurnPlayer;
    private final ModifiableGameMap actualGameMap;
    private Iterator<Player> playerIterator;

    /**
     * 
     * @param players the list of players selected at the starting menu
     * 
     * @param map     the map of the game
     */
    public TurnManagerImpl(final List<Player> players, final ModifiableGameMap map) {
        this.inGamePlayers = players.stream().sorted((x, y) -> x.getId() - y.getId()).collect(Collectors.toList());
        this.actualGameMap = map;
        this.playerIterator = this.inGamePlayers.iterator();
        this.actualTurnPlayer = this.playerIterator.next();
    }

    /**
     * At the end of each turn a player wins if he completed his objective, this
     * method watches the map and the player status to check if he won.
     * 
     * @param player the player to check victory
     * 
     * @return whether the player won the game
     */
    private boolean isWinner(final Player player) {
        return this.actualTurnPlayer.getObjective().isCompleted(this.actualGameMap, player);
    }

    private void startTurn() {
        if (this.playerIterator.hasNext()) {
            this.actualTurnPlayer = this.playerIterator.next();
        } else {
            this.playerIterator = this.inGamePlayers.iterator();
            this.actualTurnPlayer = this.playerIterator.next();
        }
    }

    /** {@inheritDoc} **/
    @Override
    public void nextTurn() {
        this.startTurn();
    }

    /** {@inheritDoc} **/
    @Override
    public Optional<Player> getWinner() {
        return this.isWinner(actualTurnPlayer) ? Optional.of(actualTurnPlayer) : Optional.empty();
    }

    /** {@inheritDoc} **/
    @Override
    public Player getTurnPlayer() {
        final Player returnPlayer = this.actualTurnPlayer;
        return returnPlayer;
    }

    /** {@inheritDoc} **/
    @Override
    public void removePlayer(final Player player) {
        this.inGamePlayers.remove(player);
        this.playerIterator = this.inGamePlayers.iterator();
        while (this.playerIterator.hasNext()) {
            if (this.playerIterator.next().equals(this.actualTurnPlayer)) {
                break;
            }
        }
    }

}
