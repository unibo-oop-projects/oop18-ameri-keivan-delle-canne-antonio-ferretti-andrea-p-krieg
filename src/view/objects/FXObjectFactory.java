package view.objects;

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
