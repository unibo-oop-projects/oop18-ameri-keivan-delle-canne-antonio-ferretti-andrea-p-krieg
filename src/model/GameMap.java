package model;

import java.util.Optional;

import model.objects.Structure;
import model.objects.Terrain;
import model.objects.unit.Unit;
import util.Coordinates;

//TODO add remaining methods, implementation with graph, elements have to be accessible from cords
//in mappa c'è mappa con cords, grafo calcolato quando movimento, si aggiungono al grafo solo caselle valide per movimento(inteso come è adesso(in range del movimento), nodi raggiungibili sono movimento effettivo
/**
 * 
 * The game map. It's composed of cases, each of wich have a terrain as a base.
 * On cases can be built structures, wich can also be destroyed. Cases can
 * contain unit, tha can move on them.
 *
 */
public interface GameMap {

    public int getMapSize();

    /**
     * 
     * @return the Unit on the case if present
     */
    Optional<Unit> getUnit(Coordinates cords);

    /**
     * @param unit the unit that tries to step on the case
     * @return wheter the passed unit can step on the case
     */
    boolean canStep(Coordinates cords, Unit unit);

    /**
     * @return the terrain of the case
     */
    Terrain getTerrain(Coordinates cords);

    /**
     * builds the passed structure on the terrain.
     * 
     * @param structure the structure to build
     */
    void setStructure(Coordinates cords, Structure structure);

    /**
     * @return the structure associated with this terrain if any
     */
    Optional<Structure> getStructure(Coordinates cords);

    /**
     * removes the structure specific for the terrain.
     */
    void removeStructure(Coordinates cords);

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
    void onStep(Coordinates cords, Unit unit);

    /**
     * 
     * @param pg to set on the case
     * @throws IllegalStateException if the case is already occupied by another Pg
     */
    void setUnit(Coordinates cords, Unit unit);

    /**
     * removes the unit from the case in position cords.
     * 
     * @param cords
     * @throws IllegalStateException if there is no Unit in the case
     */
    public void removeUnit(Coordinates cords);

}
