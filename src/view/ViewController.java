package view;

import java.util.Map;

import controller.MainController;
import javafx.fxml.FXML;
import javafx.scene.control.Cell;
import javafx.scene.layout.GridPane;
import util.Coordinates;

/**
 * Manages the View part of the application, it's used by the main controller to
 * draw specific views and gives the main controller informations about the user
 * input.
 */
public interface ViewController {

    /**
     * draws the in game view (the map and the side menu).
     * 
     * @param map a map from position to id of the sprite to draw
     */
    void drawGameMap(Map<Coordinates, Case> map);

    // TODO
    // void drawSideMenu(SideMenu menu);

    /**
     * used to set the main controller.
     * 
     * @param main the main controller
     */
    void setMainControler(MainController main);

}
