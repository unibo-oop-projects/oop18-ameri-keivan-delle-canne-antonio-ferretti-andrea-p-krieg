package model.resources;

/**
 * Every Resource that consists of a name.
 */
public class AbstractResource implements Resource {

    private final String name;

    /**
     * @param name the name of the Resource
     */
    public AbstractResource(final String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return this.name;
    }

}
