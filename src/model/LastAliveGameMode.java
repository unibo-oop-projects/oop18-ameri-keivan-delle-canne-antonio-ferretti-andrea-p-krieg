package model;

/**
 * The default game mode that is: each player starts from his own capital with
 * one soldier and wins if he's the only player left on the map.
 */
public class LastAliveGameMode implements GameRules {

    // TODO define the initial values based on the players' selection menu
    // private final int mapSize = 5 + 2 * nOfPlayers;
    private final int nOfPlayers = 2;
    private final int mapSize = 15;

    @Override
    public int getMapSize() {
        return this.mapSize;
    }

    @Override
    public int numberOfPlayers() {
        return this.nOfPlayers;
    }

    @Override
    public Objective generateObjective() {
        return new LastStandingObjective();
    }

    @Override
    public int getInitialValues() {
        return 100;
    }

}
