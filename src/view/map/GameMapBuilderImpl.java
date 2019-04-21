package view.map;

import java.nio.channels.IllegalSelectorException;
import java.util.HashMap;
import java.util.Map;

import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import util.Coordinates;
import view.objects.ImageFactory;
import view.objects.ImageFactoryWithCache;

/**
 * TODO try composite pattern, do it in all the if Optional.isPresent then .... 
 * package protected.
 */
class GameMapBuilderImpl implements GameMapBuilder {

    //TODO add scaling info
    private final Map<Coordinates, CaseBuilder<StackPane>> map;
    private final int size;
    private boolean built;
    private final ImageFactory imageFactory = new ImageFactoryWithCache();

    GameMapBuilderImpl(final Map<Coordinates, Image> base) {
        this.map = new HashMap<>();
        this.size = (int) Math.sqrt(base.size());
        for (int i = 0; i < this.size; i++) {
            for (int j = 0; j < this.size; j++) {
                Coordinates cords = new Coordinates(i, j);
                this.map.put(cords, new StackPaneCaseBuilder(base.get(cords), imageFactory));
            }
        }
    }

    /**{@inheritDoc}**/@Override
    public GameMapBuilderImpl setTop(final Coordinates cords, final String id) {
        this.map.get(cords).setTop(id);
        return this;
    }

    /**{@inheritDoc}**/@Override
    public GameMapBuilderImpl setBottom(final Coordinates cords, final String id) {
        this.map.get(cords).setBottom(id);
        return this;
    }

    /**{@inheritDoc}**/@Override
    public GameMapBuilderImpl setBorder(final Coordinates cords, final String id) {
        this.map.get(cords).setBorder(id);
        return this;
    }

    /**{@inheritDoc}**/@Override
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
                Coordinates cords = new Coordinates(x, y);
                StackPane cell = this.map.get(cords).build();
                cell.prefHeightProperty().bind(result.heightProperty().divide(size));
                cell.prefWidthProperty().bind(result.widthProperty().divide(size));
                result.add(cell, x, y);
            }
        }
        return result;
    }
}
