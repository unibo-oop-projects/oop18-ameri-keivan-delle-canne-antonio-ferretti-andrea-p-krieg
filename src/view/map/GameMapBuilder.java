package view.map;

import javafx.scene.layout.GridPane;
import util.Coordinates;

/**
 *it builds a map on top of a preset background, setting the variable layers.
 */
public interface GameMapBuilder {
    GameMapBuilderImpl setTop(Coordinates cords, String id);

    GameMapBuilderImpl setBottom(Coordinates cords, String id);

    GameMapBuilderImpl setBorder(Coordinates cords, String id);

    GridPane build();
}
