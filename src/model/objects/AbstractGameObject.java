package model.objects;

/**
 * implements the way the object id is retrieved.
 */
public abstract class AbstractGameObject implements GameObject {

    @Override
    public Id getId() {
        return new Id(this.getClass().getSimpleName());
    }

}
