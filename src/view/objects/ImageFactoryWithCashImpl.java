package view.objects;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import javax.print.attribute.HashAttributeSet;

import javafx.scene.image.Image;

/**
 * 
 * a factory that generates sprites form a Sprite file path relative to the
 * directory containing the sprites.
 */

public class ImageFactoryWithCashImpl implements ImageFactoryWithCash {


    private final Map<String, Image> loaded = new HashMap<>();

    @Override
    public Image getImageFromRelativePath(final String path) {

        if (loaded.containsKey(path)) {
            return loaded.get(path);
        } else {
            loaded.put(path, new Image(getURLFromPath(path).toString()));
            return loaded.get(path);
        }
    }

    private URL getURLFromPath(final String path) {
        return ClassLoader.getSystemResource(path);
    }

    @Override
    public void clearCash() {
        loaded.clear();
    }

}
