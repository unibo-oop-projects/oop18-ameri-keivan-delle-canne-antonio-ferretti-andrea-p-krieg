package model;

import javafx.util.Pair;

/**
 * Establish the Rules for the Game in order to set up the map.
 */
public interface GameRules {
    /**
     * 
     * @return the selected size of the map for this game
     */
    Pair<Integer, Integer> getMapSize();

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

    /**
     * @return the max values for each resource
     */
    int getMaxValues();

    /**
     * @return the description of this GameRule
     */
    String getDescription();

}
