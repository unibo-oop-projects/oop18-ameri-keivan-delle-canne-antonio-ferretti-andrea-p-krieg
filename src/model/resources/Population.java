package model.resources;

/**
 * Population resource.
 * Implemented using Singleton pattern.
 */
public class Population implements Resource {

    private static final String NAME = "Population";

    private static final Population SINGLETON = new Population();

    private final String name;

    /**
     * @return the singleton
     */
    public static Population getPopulation() {
        return SINGLETON;
    }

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
