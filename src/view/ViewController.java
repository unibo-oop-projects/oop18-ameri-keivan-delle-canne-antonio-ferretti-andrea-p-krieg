package view;

import java.util.Map;
import java.util.Optional;

import controller.MainController;
import model.objects.GameObject;
import model.objects.unit.Unit;
import util.Coordinates;
import view.map.VariableCasePart;

/**
 * Manages the View part of the application, it's used by the main controller to
 * draw specific views and gives the main controller informations about the user
 * input.
 */
public interface ViewController {

    /**
     * sets the background of the map, the part that won't change.
     * 
     * @param map a map from position to id of the sprite to draw
     */
    void initializeGameMap(Map<Coordinates, String> map);

    /**
     * updates the map drawing the variable parts of it.
     * 
     * @param map a map from position to id of the sprite to draw
     * @throws IllegalStateException if initializeGame map hasn't been called yet
     */
    void updateGameMap(Map<Coordinates, VariableCasePart> map);

    /**
     * 
     */
    void setSelectionMenu();

    /**
     * 
     */
    void setPlayerMenu();

    /**
     * when everything is ready draws the view.
     * @throws IllegalStateException if initializeGame map hasn't been called yet
     */
    void draw();

    /**
     * used to set the main controller.
     * 
     * @param main the main controller
     */
    void setMainControler(MainController main);

    /**
     * Ameri.
     * 
     * @param gameObject aggiorno ad ogni selezione il bottom side menu;
     * 
     */
    void updateBottomSideMenu(Optional<GameObject> gameObject);
}
