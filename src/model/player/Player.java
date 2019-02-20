package model.player;

import model.Objective;
import model.resources.Resource;

/**
 * This interface models a Player for the current game.
 */
public interface Player {
    /**
     * 
     * @return the name of the player
     */
    String getName();
    /**
     * 
     * @return the unique identifier of the player
     */
    int getId();
    /**
     * 
     * @return the tribe of the player
     */
    Tribe getTribe();

    /**
     * 
     * @param resource the resource to which know the quantity
     * 
     * @return the owned quantity of the passed resource
     */
    int getResource(Resource resource);

    // scan the map and find the resource producers with Player as owner and gets
    // quantity and Resource
    /**
     * @param resource the resource to be added
     * 
     * @param quantity the quantity of the resource to be added
     * 
     * @throws IllegalArgumentException if quantity is negative
     */
    void addResource(Resource resource, int quantity);

    /**
     * @param resource the resource to be decreased
     * 
     * @param quantity the quantity to be decreased
     * 
     * @throws IllegalArgumentException if the remaining quantity is negative
     */
    void decreaseResource(Resource resource, int quantity);
    
    /**
     * 
     * @return the objective of the player
     */
    Objective getObjective();
}
