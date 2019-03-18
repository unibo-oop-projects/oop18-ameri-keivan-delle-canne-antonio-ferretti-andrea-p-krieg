package model.resources;

/**
 * Models each Resource that consists of a name.
 */
public abstract class AbstractResource implements Resource {

    private String name;

    /**
     * @param name the name of this resource
     */
    public AbstractResource(final String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return this.name;
    }

}
