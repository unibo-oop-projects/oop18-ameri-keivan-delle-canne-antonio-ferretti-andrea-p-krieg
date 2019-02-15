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

public class FXObjectFactoryWithCashImpl implements FXObjectFactoryWithCash {

    // info about the directory containing the sprites and the sprites file
    // extension
    private static final String SPRITES_PATH = "sprites" + System.getProperty("file.separator");
    private static final String SPRITES_EXTENSION = ".png";

    private final Map<String, Image> loaded = new HashMap<>();

    @Override
    public FXObject objectFromId(final ViewObject.Id id) {

        return new FXObject() {

            // private final Image image = new Image(getURLFromId(id).toString());

            @Override
            public ViewObject.Id getId() {
                return id;
            }

            private URL getURLFromId(final ViewObject.Id id) {
                return ClassLoader.getSystemResource(SPRITES_PATH + id.get() + SPRITES_EXTENSION);
            }

            @Override
            public Image getImage() {
                if (loaded.containsKey(id.get())) {
                    return loaded.get(id.get());
                } else {
                    loaded.put(id.get(), new Image(getURLFromId(id).toString()));
                    return new Image(getURLFromId(id).toString());
                }
            }
        };
    }

    @Override
    public void clearCash() {
        loaded.clear();
    }

}
