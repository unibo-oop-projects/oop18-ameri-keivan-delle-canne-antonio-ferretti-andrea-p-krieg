package model.objects;

import java.util.HashSet;
import java.util.Set;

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
