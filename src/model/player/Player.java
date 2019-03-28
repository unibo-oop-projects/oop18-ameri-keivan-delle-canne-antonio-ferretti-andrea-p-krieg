package model.player;

import java.util.Map;

import model.Objective;
import model.player.skilltree.SkillTree;
import model.races.Race;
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
    Race getRace();

    /**
     * 
     * @param resource the resource to which know the quantity
     * 
     * @return the owned quantity of the passed resource
     */
    int getResource(Resource resource);

    /**
     * @return the map of the resources owned by this player
     */
    Map<Resource, Integer> getResourceMap();

    /**
     * @param resource the resource to be increased
     * 
     * @param quantity the quantity to be increased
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

    /**
     * AMERI.
     * 
     * @return player's skilltree;
     */
    SkillTree getSkillTree();

}
