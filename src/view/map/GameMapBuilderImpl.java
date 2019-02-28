package view.map;

import java.nio.channels.IllegalSelectorException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javafx.scene.Parent;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import model.CaseFactoryImpl;
import util.Coordinates;
import util.CoordinatesImpl;
import view.objects.ImageFactory;
import view.objects.ImageFactoryWithCache;

/**
 * TODO try composite pattern, do it in all the if Optional.isPresent then .... 
 * package protected.
 */
class GameMapBuilderImpl implements GameMapBuilder {

    //TODO add scaling info
    private final Map<Coordinates, CaseBuilder> map;
    private final int size;
    private boolean built;
    private final ImageFactory imageFactory = new ImageFactoryWithCache();

    public GameMapBuilderImpl(Map<Coordinates, Image> base) {
        this.map = new HashMap<>();
        this.size = (int) Math.sqrt(base.size());
        for (int i = 0; i < this.size; i++) {
            for (int j = 0; j < this.size; j++) {
                Coordinates cords = new CoordinatesImpl(i, j);
                this.map.put(cords, new CaseBuilderImpl(base.get(cords), imageFactory));
            }
        }
    }

    @Override
    public GameMapBuilderImpl setTop(Coordinates cords, String id) {
        this.map.get(cords).setTopLayer(id);
        return this;
    }

    @Override
    public GameMapBuilderImpl setBottom(Coordinates cords, String id) {
        this.map.get(cords).setBottomLayer(id);
        return this;
    }

    @Override
    public GameMapBuilderImpl setBorder(Coordinates cords, String id) {
        this.map.get(cords).setBorder(id);
        return this;
    }

    @Override
    public GridPane build() {
        if (this.built) {
            throw new IllegalSelectorException();
        }
        this.built = true;
        GridPane result = new GridPane();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                final int x = i;
                final int y = j;
                Coordinates cords = new CoordinatesImpl(x, y);
                StackPane cell = this.map.get(cords).get();
                cell.prefHeightProperty().bind(result.heightProperty().divide(size));
                cell.prefWidthProperty().bind(result.widthProperty().divide(size));
                cell.setStyle("-fx-border-color: black;");
                result.add(cell, x, y);
            }
        }
        return result;
    }
}
