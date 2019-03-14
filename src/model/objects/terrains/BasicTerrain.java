package model.objects.terrains;

import java.util.Optional;
import java.util.Set;

import model.objects.AbstractGameObject;
import model.objects.abilities.Ability;

/**
 * It's the terrain without any particular thing.
 */
public class BasicTerrain extends AbstractGameObject implements Terrain {

    private static final String ID = "Base";

    @Override
    public Optional<Set<Ability>> getRequiredAbilities() {
        return Optional.empty();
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
