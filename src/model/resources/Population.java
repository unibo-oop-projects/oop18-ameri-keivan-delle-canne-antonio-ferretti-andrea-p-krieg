package model.resources;

/**
 * Population resource.
 */
public class Population implements Resource {

    private static final String NAME = "Population";

    private final String name;

    /**
     * Initiate the class.
     */
    public Population() {
        this.name = NAME;
    }

    /**
     * @return the name of the class
     */
    public String getName() {
        return this.name;
    }

}
