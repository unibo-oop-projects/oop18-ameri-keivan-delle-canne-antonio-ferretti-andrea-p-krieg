package model.objects;

import java.util.Set;

/**
 * A terrain can have on it a structure or nothing. 
 * In some terrains structures can't be built.
 */
public interface Terrain extends GameObject {

    /**
     * 
     * @return the abilities required to step on this terrain
     */
    Set<Ability> getRequiredAbilities();
    /**
     * 
     * @return whether the selected terrain has a structure
     */
    boolean containsStructure();

}
