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
//in mappa c'è mappa con cords, grafo calcolato quando movimento, si aggiungono al grafo solo caselle valide per movimento(inteso come è adesso(in range del movimento), 
//nodi raggiungibili sono movimento effettivo
/**
 * 
 * The game map. It's composed of cases each having a terrain as a base.
 * On cases can be built structures, which can also be destroyed. Cases can
 * contain pg, that can move on them.
 *
 */
public interface GameMap {
    /**
     * 
     * @return the size of the game map
     */
    int getMapSize();

    /**
     * @param cords the cords to be checked for the pg
     * 
     * @return the Pg on the case at the given cords if present
     */
    Optional<Pg> getPg(Coordinates cords);

    /**
     * @param pg the pg that tries to step on the case
     * 
     * @param cords the cords of the case in which the pg wants to step
     * 
     * @return wheter the passed pg can step on the case
     */
    boolean canStep(Coordinates cords, Pg pg);

    /**
     * @param cords the cords of the case to be checked for the terrain
     * 
     * @return the terrain of the case
     */
    Terrain getTerrain(Coordinates cords);

    /**
     * Builds the selected structure on the terrain at the given cords.
     * 
     * @param cords the cords of the case to be modified
     * 
     * @param structure the structure to be built
     */
    void setStructure(Coordinates cords, Structure structure);

    /**
     * @param cords the cords of the case to be checked for the structure
     * 
     * @return the structure associated with this terrain if present, Optional.Empty otherwise
     */
    Optional<Structure> getStructure(Coordinates cords);

    /**
     * Removes the structure specific for the terrain.
     * 
     * @param cords the cords of the case of the structure to be removed
     * 
     * @throws IllegalArgumentException if there isn't a structure in this case
     */
    void removeStructure(Coordinates cords);

    /**
     * Handle the action of the Pg in the selected case, that is to conquer the structure on it if present.
     * 
     * @param cords the cords of the case in which the structure has to be conquered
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
     * @param cords the cords of the case in which the pg is moving
     * 
     * @param pg the pg to be put in the case
     * 
     * @throws IllegalStateException if the case is already occupied by another Pg
     */
    void setPg(Coordinates cords, Pg pg);

    /**
     * Removes the pg from the case at the given cords.
     * 
     * @param cords the cords of the case in which the pg is moving away
     * 
     * @throws IllegalStateException if there is no Pg in the case
     */
    void removePg(Coordinates cords);

}
