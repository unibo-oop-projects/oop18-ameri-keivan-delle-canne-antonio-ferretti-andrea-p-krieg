package model.resources;

/**
 * Population resource.
 */
public class Population extends AbstractResource {

    private static final String NAME = "Population";
    private static final int MODIFIER = 100;

    /**
     * Initiate the class.
     */
    public Population() {
        super(NAME);
        super.addModifier(MODIFIER);
    }

}
