package model;

import java.util.List;
import java.util.Optional;

import model.objects.GameObject;
import model.objects.Pg;
import model.objects.Structure;
import model.objects.Terrain;
import model.player.Player;
import util.Coordinates;
import view.Selection;

/**
 * Used by the main controller to get information about the map status and to
 * give model commands.
 */
public interface ModelController {


    /**
     * tells the model a cell has been selected and to arragne itself in funciton of
     * it.
     * 
     * @param cords
     */
    void selectCell(Coordinates cords);

    /**
     * used by the controller to draw the view.
     * 
     * @param cords
     */
    Optional<Pg> getPg(Coordinates cords);
    
    Optional<Structure> getStructure(Coordinates cords);

    Terrain getTerrain(Coordinates cords);

    /**
     * @param cords
     * @return the selction of the case
     */
    Optional<Selection> getSelection(Coordinates cords);

    public int getMapSize();

    public Optional<GameObject> getActualSelection();

}
