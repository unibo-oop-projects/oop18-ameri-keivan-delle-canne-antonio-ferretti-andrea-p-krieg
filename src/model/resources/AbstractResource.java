package model.resources;

/**
 * Models each Resource that consists of a name.
 */
public class AbstractResource implements Resource {

    private final String name;

    /**
     * @param name the name of this Resource
     */
    public AbstractResource(final String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return this.name;
    }

}
