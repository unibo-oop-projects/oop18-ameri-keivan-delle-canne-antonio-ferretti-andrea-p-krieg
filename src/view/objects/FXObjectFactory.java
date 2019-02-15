package view.objects;

import javafx.scene.image.Image;

/**
 * generates objects for the view.
 */
public interface FXObjectFactory {

    /**
     * 
     * @param id object's id
     * @return the object associated with the id
     */
    FXObject objectFromId(ViewObject.Id id);

}
