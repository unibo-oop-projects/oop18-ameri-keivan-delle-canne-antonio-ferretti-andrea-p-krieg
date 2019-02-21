package model;

import java.util.Optional;

import model.objects.GameObject;
import model.objects.Structure;
import model.objects.Terrain;
import model.objects.unit.Unit;

/**
 * the case of the map game map. da mettere privato in GameMap o package
 * protected
 */
public interface Case extends GameObject {
    /**
     * 
     * @return the Unit on the case if present
     */
    Optional<Unit> getUnit();

    /**
     * @param unit the unit that tries to step on the case
     * @return wheter the passed unit can step on the case
     */
    boolean canStep(Unit unit);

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
     * when stepping on a case, the unit conquers any structure on it if present.
     * 
     * @param pg the unit that steps on the case
     * 
     * @throws IllegalArgumentException if the Unit can't step on the case
     * 
     * @throws IllegalStateException    if the case is already occupied by another
     *                                  Unit
     */
    void onStep(Unit unit);

    /**
     * 
     * @param unit to set on the case
     * @throws IllegalStateException if the case is already occupied by another Unit
     */
    void setUnit(Unit unit);

    /**
     * removes the unit from the case in position cords.
     * 
     * @throws IllegalStateException if there is no Unit in the case
     */
    void removeUnit();

}
