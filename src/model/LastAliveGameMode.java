package model;

import javafx.util.Pair;

/**
 * The default game mode that is: each player starts from his own capital with
 * one soldier and wins if he's the only player left on the map.
 */
public class LastAliveGameMode implements GameRules {

    private static final String DESCRIPTION = "Last Alive";
    private static final String LONG_DESCRIPTION = "The last Player surviving wins the game";
    private static final LastAliveGameMode SINGLETON = new LastAliveGameMode();
    private static final int N_OF_PLAYERS = 2;

    private static final int INITIAL_VALUES = 250;
    private static final int MAX_VALUES = 10000;

    private final Pair<Integer, Integer> mapSize = new Pair<Integer, Integer>(20, 20);

    /**
     * @return the singleton
     */
    public static LastAliveGameMode getLastAliveGameMode() {
        return SINGLETON;
    }

    /** {@inheritDoc} **/
    @Override
    public Pair<Integer, Integer> getMapSize() {
        return this.mapSize;
    }

    /** {@inheritDoc} **/
    @Override
    public int numberOfPlayers() {
        return this.N_OF_PLAYERS;
    }

    /** {@inheritDoc} **/
    @Override
    public Objective generateObjective() {
        return new LastStandingObjective();
    }

    /** {@inheritDoc} **/
    @Override
    public int getInitialValues() {
        return INITIAL_VALUES;
    }

    /** @inheritDoc} **/ @Override
    public int getMaxValues() {
        return MAX_VALUES;
    }

    /** @inheritDoc} **/ @Override
    public String getDescription() {
        return DESCRIPTION + "\n" + LONG_DESCRIPTION;
    }

}
