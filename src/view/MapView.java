package view;

import java.util.Map;

import controller.MapController;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import sidemenu.bottom.BottomSideMenuController;
import util.Coordinates;
import util.CoordinatesImpl;
import view.map.GameMapBuilder;
import view.map.GameMapBuilderFactory;
import view.map.GameMapBuilderFactoryFromBackground;
import view.map.VariableCasePart;

/**
 * the view of the map.
 */
public class MapView implements SecondaryView {

    private MapController controller;
    private GameMapBuilderFactory gameMapBuilderFactory; // this factory produces map builders at each refresh always
                                                         // starting from the already generated terrain
    private GameMapBuilder gameMapToDraw; // this is a map builder generated at each refresh
    private boolean controllerSet;
    private boolean mapBuilt;

    /**
     * 
     * @param controller the controller of the view
     * 
     * @param map        the base of the map, consisting only of the terrains, this
     *                   part is permanent and won't be updated
     */
    public MapView() {
    }

    /**
     * sets the controller for this view.
     * 
     * @param controller the controller to set
     */
    public void setController(final MapController controller) {
        if (this.controllerSet) {
            throw new IllegalStateException();
        }
        this.controller = controller;
        this.controllerSet = true;
    }

    /**{@inheritDoc}**/@Override
    public void update() {
        if (!this.mapBuilt) {
            this.gameMapBuilderFactory = new GameMapBuilderFactoryFromBackground(this.controller.getTerrains());
            this.mapBuilt = true;
        }
        final Map<Coordinates, VariableCasePart> map = this.controller.getActualMapState();
        this.gameMapToDraw = this.gameMapBuilderFactory.get();
        map.entrySet().stream().forEach(e -> {
            VariableCasePart varCase = e.getValue();
            if (varCase.getBottom().isPresent()) {
                this.gameMapToDraw.setBottom(e.getKey(), varCase.getBottom().get());
            }
            if (varCase.getTop().isPresent()) {
                this.gameMapToDraw.setTop(e.getKey(), varCase.getTop().get());
            }
            if (varCase.getBorder().isPresent()) {
                this.gameMapToDraw.setBorder(e.getKey(), varCase.getBorder().get());
            }

        });
    }

    /**{@inheritDoc}**/@Override
    public Region get() {
        GridPane grid = this.gameMapToDraw.build();
        grid.setBorder(new Border(
                new BorderStroke(Color.BLACK, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));
        grid.prefHeightProperty().bind(grid.heightProperty());
        grid.prefWidthProperty().bind(grid.widthProperty());
        grid.getChildren().forEach(c -> {
            c.setOnMouseClicked(e -> this.controller
                    .cellHit(new CoordinatesImpl(GridPane.getColumnIndex(c), GridPane.getRowIndex(c))));
        });
        return grid;
    }

}
