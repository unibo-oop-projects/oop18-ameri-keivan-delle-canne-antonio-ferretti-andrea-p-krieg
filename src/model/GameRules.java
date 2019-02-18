package model;

public interface GameRules {

    int getMapSize();

    int numberOfPlayers();

    /**
     * 
     * @return an objective, can be random depending on the game mode
     */
    Objective generateObjective();

}
