package view.map;

import javafx.scene.layout.GridPane;
import util.Coordinates;

//TODO make generic and use it in the controller
/**
 * it builds a map on top of a preset background, setting the variable layers.
 */
public interface GameMapBuilder {

    /**
     * sets the top element of the case in position cords to id.
     * @param cords the position of the case
     * @param id to assign to the case
     * @return the builder
     */
    GameMapBuilderImpl setTop(Coordinates cords, String id);

    /**
     * sets the top element of the case in position cords to id.
     * @param cords the position of the case
     * @param id to assign to the case
     * @return the builder
     */
    GameMapBuilderImpl setBottom(Coordinates cords, String id);

    /**
     * sets the top element of the case in position cords to id.
     * @param cords the position of the case
     * @param id to assign to the case
     * @return the builder
     */
    GameMapBuilderImpl setBorder(Coordinates cords, String id);

    /**
     * the build method.
     * @return the view of the map.
     */
    GridPane build();
}
