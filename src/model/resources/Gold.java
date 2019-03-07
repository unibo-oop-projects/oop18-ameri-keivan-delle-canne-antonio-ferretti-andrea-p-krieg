package model.resources;

/**
 * Gold Resource. Implemented using Singleton pattern.
 */
public class Gold implements Resource {

    private static final String NAME = "Gold";

    private static final Gold SINGLETON = new Gold();

    private final String name;

    /**
     * Initiates the class.
     */
    public Gold() {
        this.name = NAME;
    }

    /**
     * @return the singleton
     */
    public static Gold getGold() {
        return SINGLETON;
    }

    /**
     * @return the name of the class
     */
    public String getName() {
        return this.name;
    }

}
