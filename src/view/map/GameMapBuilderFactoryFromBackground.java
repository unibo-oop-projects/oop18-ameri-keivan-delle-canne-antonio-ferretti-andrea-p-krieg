package view.map;

import java.util.Map;
import java.util.stream.Collectors;

import javafx.scene.image.Image;
import javafx.util.Pair;
import util.Coordinates;
import view.objects.ImageFactory;
import view.objects.ImageFactoryWithCache;

/**
 * return builders of the view game map with the background already set. It's
 * useful since the background never changes.
 */
public class GameMapBuilderFactoryFromBackground implements GameMapBuilderFactory {
    private final ImageFactory imageFactory = new ImageFactoryWithCache();
    private final Map<Coordinates, Image> base;

    /**
     * 
     * @param background the background of the map, this will be cached for better performance
     */
    public GameMapBuilderFactoryFromBackground(final Map<Coordinates, String> background) {
        this.base = background.entrySet().stream()
                .map(e -> new Pair<>(e.getKey(), this.imageFactory.getImageFromRelativePath(e.getValue())))
                .collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    }

    /**{@inheritDoc}**/@Override
    public GameMapBuilder get() {
        return new GameMapBuilderImpl(this.base);
    }
}
