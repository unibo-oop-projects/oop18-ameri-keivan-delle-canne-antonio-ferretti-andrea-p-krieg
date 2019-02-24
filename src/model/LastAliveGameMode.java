package model;

/**
 * The default game mode that is: each player starts from his own capital with one soldier and wins if he's the only player left on the map.
 */
public class LastAliveGameMode implements GameRules {

    // TODO define the initial values based on the players' selection menu
    //private final int mapSize = 5 + 2 * nOfPlayers;
    
    @Override
    public int getMapSize() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int numberOfPlayers() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public Objective generateObjective() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public int getInitialValues() {
        // TODO Auto-generated method stub
        return 0;
    }

}
