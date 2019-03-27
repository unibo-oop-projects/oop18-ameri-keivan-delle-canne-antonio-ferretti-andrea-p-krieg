package model.objects.abilities;

/**
 * The ability to walk on water.
 * Implemented using Singleton pattern.
 */
public class WalkOnWaterAbility implements Ability {

    private static final String ID = "WalkOnWater";

    private static final WalkOnWaterAbility SINGLETON = new WalkOnWaterAbility();

    /**
     * @return the singleton
     */
    public static WalkOnWaterAbility getWalkOnWaterAbility() {
        return SINGLETON;
    }

    /**{@inheritDoc}**/@Override
    public String getId() {
        return ID;
    }

}
