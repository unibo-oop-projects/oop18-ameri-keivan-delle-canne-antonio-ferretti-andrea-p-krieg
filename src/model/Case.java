package model;

import java.util.Optional;

import model.objects.GameObject;
import model.objects.Pg;
import model.objects.Structure;
import model.objects.Terrain;
//Da mettere privato in GameMap o package protected
/**
 * This interface models each case of the game map.
 */
public interface Case extends GameObject {
    /**
     * 
     * @return the Pg if present, Optional.Empty otherwise.
     */
    Optional<Pg> getPg();

    /**
     * @param pg the pg that tries to step on the case
     * @return whether the passed pg can step on the case
     */
    boolean canStep(Pg pg);

    /**
     * @return the terrain of the case
     */
    Terrain getTerrain();

    /**
     * Builds the selected structure on the terrain.
     * 
     * @param structure the structure to be built
     */
    void setStructure(Structure structure);

    /**
     * @return the structure associated with this terrain if present
     */
    Optional<Structure> getStructure();

    /**
     * Removes the structure associated with the terrain.
     */
    void removeStructure();

    /**
     * Handles the action for the pg in the stepping case, which is conquering the structure on it if present.
     * 
     * @param pg the pg that steps on the case
     * 
     * @throws IllegalArgumentException if the Pg can't step on the case
     * 
     * @throws IllegalStateException    if the case is already occupied by another
     *                                  Pg
     */
    void onStep(Pg pg);

    /**
     * 
     * @param pg the pg that will occupy the case
     * @throws IllegalStateException if the case is already occupied by another Pg
     */
    void setPg(Pg pg);

    /**
     * Removes the occupying pg from the case in position cords.
     * 
     * @throws IllegalStateException if there is no Pg in the case
     */
    void removePg();

}
