package view.objects;

import java.net.URL;

import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import view.objects.ViewObject.Id;

/**
 * 
 * a factory that generates sprites form a Sprite file path relative to the directory containing the sprites.
 */

public class FXObjectFactoryImpl implements FXObjectFactory {

    //info about the directory containing the sprites and the sprites file extension
    private static final String SPRITES_PATH = "sprites" + System.getProperty("file.separator");
    private static final String SPRITES_EXTENSION = ".png";

    @Override
    public FXObject objectFromId(final ViewObject.Id id) {
        return new FXObject() {

            private final Image image = new Image(getURLFromId(id).toString());

            @Override
            public ViewObject.Id getId() {
                return id;
            }

            private URL getURLFromId(final ViewObject.Id id) {
                return ClassLoader.getSystemResource(SPRITES_PATH + id.get() + SPRITES_EXTENSION);
            }

            @Override
            public Image getImage() {
                return new Image(getURLFromId(id).toString());
            }
        };
    }

}
