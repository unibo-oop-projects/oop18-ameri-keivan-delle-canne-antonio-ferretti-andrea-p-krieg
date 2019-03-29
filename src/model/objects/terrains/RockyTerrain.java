package model.objects.terrains;

import java.util.Optional;
import java.util.Set;

import model.objects.AbstractGameObject;
import model.objects.abilities.Ability;

/**
 * The terrain on which mines can be built.
 */
public class RockyTerrain extends AbstractGameObject implements Terrain {

    private static final String ID = "Rock";

    /**{@inheritDoc}**/@Override
    public Optional<Set<Ability>> getRequiredAbilities() {
        return Optional.empty();
    }

    /**{@inheritDoc}**/@Override
    public String getId() {
        return ID;
    }

    /**{@inheritDoc}**/@Override
    public String getDescription() {
        return ID;
    }
}
