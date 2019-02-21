package model.objects;

import java.util.HashSet;
import java.util.Set;

/**
 * It's the terrain without any particular thing.
 */
public class BasicTerrain extends AbstractTerrain {

    @Override
    public Set<Ability> getRequiredAbilities() {
        return new HashSet<>();
    }

    @Override
    public boolean containsStructure() {
        return false;
    }
}
