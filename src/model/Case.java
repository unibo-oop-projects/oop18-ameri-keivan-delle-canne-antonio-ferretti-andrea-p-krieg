package model;

import java.util.Optional;

import model.objects.GameObject;
import model.objects.Pg;
import model.objects.Structure;
import model.objects.Terrain;

/**
 *the case of the map game map.
 */
public interface Case extends GameObject {
    /**
     * 
     * @return the Pg on the case if present
     */
    Optional<Pg> getPg();

    /**
     * @param pg the pg that tries to step on the case
     * @return wheter the passed pg can step on the case
     */
    boolean canStep(Pg pg);

    /**
     * @return the terrain of the case
     */
    Terrain getTerrain();

    /**
     * builds the passed structure on the terrain.
     * 
     * @param structure the structure to build
     */
    void setStructure(Structure structure);

    /**
     * @return the structure associated with this terrain if any
     */
    Optional<Structure> getStructure();

    /**
     * removes the structure specific for the terrain.
     */
    void removeStructure();

    /**
     * does stuff when a pg steps on the case.
     * 
     * @param pg the pg that steps on the case
     * 
     * @throws IllegalArgumentException if the Pg can't step on the case
     * 
     * @throws IllegalStateException if the case is already occupied by another Pg
     */
    void onStep(Pg pg);

    /**
     * 
     * @param pg to set on the case
     * @throws IllegalStateException if the case is already occupied by another Pg
     */
    public void setPg(Pg pg);

}
