package model.objects.structures;

import java.util.Optional;

import model.objects.GameObject;
import model.objects.terrains.Terrain;
import model.player.Player;

/**
 * 
 * Stuffs that can be built on the terrain.
 */
public interface Structure extends GameObject {

    /**
     * @param terrain the terrain on which the structure has to be built
     * 
     * @return whether the structure can be built on the passed terrain
     */
    boolean canBeBuilt(Terrain terrain);

    /**
     * This method tells that a player just step on this structure and is not its
     * owner.
     * 
     * @param player the player of the unit that step on the structure
     */
    void initiateConquer(Player player);

    /**
     * @return the player that is trying to conquer the structure
     */
    Optional<Player> getConqueror();

    /**
     * Resets the conqueror.
     */
    void endConquer();

}
