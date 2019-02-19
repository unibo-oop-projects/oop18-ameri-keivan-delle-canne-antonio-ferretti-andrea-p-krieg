package model;

import java.util.Optional;

import model.objects.GameObject;
import model.objects.Pg;
import model.objects.Structure;
import model.objects.Terrain;
import model.player.Player;
import util.Coordinates;
import view.Selection;

//TODO add remaining methods, implementation with graph, elements have to be accessible from cords
//in mappa c'è mappa con cords, grafo calcolato quando movimento, si aggiungono al grafo solo caselle valide per movimento(inteso come è adesso(in range del movimento), nodi raggiungibili sono movimento effettivo
/**
 * 
 * The game map. It's composed of cases, each of wich have a terrain as a base.
 * On cases can be built structures, wich can also be destroyed. Cases can
 * contain pg, tha can move on them.
 *
 */
public interface GameMap {

    public int getMapSize();

    /**
     * 
     * @return the Pg on the case if present
     */
    Optional<Pg> getPg(Coordinates cords);

    /**
     * @param pg the pg that tries to step on the case
     * @return wheter the passed pg can step on the case
     */
    boolean canStep(Coordinates cords, Pg pg);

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
     * when stepping on a case, the pg conquers any structure on it if present.
     * 
     * @param pg the pg that steps on the case
     * 
     * @throws IllegalArgumentException if the Pg can't step on the case
     * 
     * @throws IllegalStateException    if the case is already occupied by another
     *                                  Pg
     */
    void onStep(Coordinates cords, Pg pg);

    /**
     * 
     * @param pg to set on the case
     * @throws IllegalStateException if the case is already occupied by another Pg
     */
    void setPg(Coordinates cords, Pg pg);

    /**
     * removes the pg from the case in position cords.
     * 
     * @param cords
     * @throws IllegalStateException if there is no Pg in the case
     */
    public void removePg(Coordinates cords);

}
