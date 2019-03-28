package model.objects.abilities;

/**
 * The standard ability that allows to walk. Implemented using Singleton
 * pattern.
 */
public class WalkOnLandAbility implements Ability {

    private static final String ID = "WalkOnLand";

    private static final WalkOnLandAbility SINGLETON = new WalkOnLandAbility();

    /**
     * @return the singleton
     */
    public static WalkOnLandAbility getWalkOnLandAbility() {
        return SINGLETON;
    }

    /**{@inheritDoc}**/@Override
    public String getId() {
        return ID;
    }

}
