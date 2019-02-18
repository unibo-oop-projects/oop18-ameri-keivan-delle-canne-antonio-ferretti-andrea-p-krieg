package model;

import java.util.Map;

import model.player.Player;
import util.Coordinates;

public interface Objective {
    
    String getDescription();

    /**
     * at the end of each turn a player cn win if he has completed his objective,
     * this function watches the map and the player status to check if he won.
     * 
     * @param actualGameMap the actual state of the game map
     * @param player        the player to check victory
     * @return whether the player won the game
     */
    boolean isCompleted(Map<Coordinates, Case> actualGameMap, Player player);
}
