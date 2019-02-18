package model.player;

import model.Objective;
import model.Resource;

public interface Player {

    String getName();

    int getId();

    Tribe getTribe();

    /**
     * 
     * @param resource the resource to get
     * @return the owned quantity of the passed resource
     */
    int getResource(Resource resource);

    // scan the map and find the resource producers with Player as owner and gets
    // quantity and Resource
    /**
     * @param resource the resource to add
     * @param quantity the quantity to add
     * @throws IllegalArgumentException if quantity in negative
     */
    void addResource(Resource resource, int quantity);

    /**
     * @param resource the resource to add
     * @param quantity the quantity to add
     * @throws IllegalArgumentException if quantity in negative
     */
    void decreaseResource(Resource resource, int quantity);
    
    Objective getObjective();
}
