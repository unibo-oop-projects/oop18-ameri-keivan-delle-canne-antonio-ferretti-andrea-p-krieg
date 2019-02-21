package model;

/**
 * 
 *
 */
public interface GameRules {
    /**
     * 
     * @return the selected size of the map for this game
     */
    int getMapSize();
    /**
     * 
     * @return the selected number of players for this game
     */
    int numberOfPlayers();

    /**
     * 
     * @return an objective, can be random depending on the game mode
     */
    Objective generateObjective();
    
    /**
     * 
     * @return the initial values for the resources that depends on the game mode
     */
    int getInitialValues();

}
