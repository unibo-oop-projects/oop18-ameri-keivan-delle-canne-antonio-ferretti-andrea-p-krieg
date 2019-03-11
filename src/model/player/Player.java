package model.player;

import java.util.List;

import model.Objective;
import model.objects.unit.Unit;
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

    // scan the map and find the resource producers with Player as owner and gets
    // quantity and Resource
    /**
     * Automatically adds the resource for each producer owned.
     */
    void addResource();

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
     * Adds a new Unit for the Player.
     * 
     * @param unit the unit to be added
     */
    void addUnit(Unit unit);

    /**
     * Remove a dead/lost unit for the Player.
     * 
     * @throws IllegalArgumentException if unit isn't present.
     * 
     * @param unit the unit to be removed
     */
    void removeUnit(Unit unit);

    /**
     * 
     * @return the units owned by this Player.
     */
    List<Unit> getUnits();

    /**
     * Every beginning of the turn the Player has to reset its unities in order to
     * make them move/attack again.
     */
    void resetUnits();

    /**
     * AMERI.
     * 
     * @return player's skilltree;
     */
    SkillTree getSkillTree();
}
