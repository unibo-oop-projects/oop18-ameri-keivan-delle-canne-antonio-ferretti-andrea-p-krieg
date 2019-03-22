package model.objects.terrains;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import model.objects.AbstractGameObject;
import model.objects.abilities.Ability;
import model.objects.abilities.WalkOnLandAbility;

/**
 * It's the terrain without any particular thing.
 */
public class BasicTerrain extends AbstractGameObject implements Terrain {

    private static final String ID = "Base";

    @Override
    public Optional<Set<Ability>> getRequiredAbilities() {
        final Set<Ability> required = new HashSet<>();
        required.add(WalkOnLandAbility.getWalkOnLandAbility());
        return Optional.of(required);
    }

    @Override
    public String getId() {
        return ID;
    }

    @Override
    public String getDescription() {
        return ID; //GRASS
    }

}
