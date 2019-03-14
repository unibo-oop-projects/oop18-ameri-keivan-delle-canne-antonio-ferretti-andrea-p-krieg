package model.resources;

/**
 * Wood resource.
 * Implemented using Singleton pattern.
 */
public class Wood implements Resource {

    private static final String NAME = "Wood";

    private static final Wood SINGLETON = new Wood();

    private final String name;

    /**
     * Initiates the class.
     */
    public Wood() {
        this.name = NAME;
    }

    /**
     * @return the singleton
     */
    public static Wood getWood() {
        return SINGLETON;
    }

    /**
     * @return the name of the class
     */
    public String getName() {
        return this.name;
    }

}
