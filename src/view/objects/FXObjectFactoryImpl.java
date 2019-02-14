package view.objects;

import java.net.URL;

import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import view.objects.ViewObject.Id;

/**
 * 
 *a factory that generates sprites form a Sprite file name(or tile identifier if using tile set)
 */

public class FXObjectFactoryImpl implements FXObjectFactory {

	private static final String SPRITES_PATH = "sprites" + System.getProperty("file.separator");
	private static final String SPRITES_EXTENSION = ".png";
	
	//TODO in the future there is a table of pg associated with id or similar used from pg and sprite factory, in funciton of the id a different sprite class that has its own getImage already set up is returned, it doenst take in input its id
	
	//coordinate di default
	@Override
	public FXObject objectFromId(ViewObject.Id id) {
		return new FXObject() {
			
			private Image image = new Image(getURLFromId(id).toString());
			
			@Override
			public ViewObject.Id getId() {
				return id;
			}
			
			private URL getURLFromId(ViewObject.Id id) {
				return ClassLoader.getSystemResource(SPRITES_PATH + id.get() + SPRITES_EXTENSION);
			}

			@Override
			public Image getImage() {
				return this.image;
			}
		};
	}

}
