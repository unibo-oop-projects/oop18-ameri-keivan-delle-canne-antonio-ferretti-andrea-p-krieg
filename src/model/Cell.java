package model;

import java.util.Optional;

import model.objects.Pg;
import model.objects.Terrain;

/**
 * a cell of the game map, each cell has a Terrain and optionally can have a
 * Unit on it.
 */
public interface Cell {

    /**
     * 
     * @return the terrain on the cell
     */
    Terrain getTerrain();

    /**
     * 
     * @return the pg on the cell if present
     */
    Optional<Pg> getPg();

    /**
     * 
     * @param pg the pg to set in the cell
     * @throws IllegalStateException if there already is a Pg present
     */
    void setPg(Pg pg);

    /**
     * @throws IllegalStateException if no Pg is present
     */
    void removePg();

}
