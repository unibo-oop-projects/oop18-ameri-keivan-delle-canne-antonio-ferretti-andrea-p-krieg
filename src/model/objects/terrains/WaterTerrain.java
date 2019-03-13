package model.objects.terrains;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import model.objects.AbstractGameObject;
import model.objects.abilities.Ability;
import model.objects.abilities.WalkOnWaterAbility;

/**
 * The water structure on which only ships can go and only ports can be built
 * on.
 */
public class WaterTerrain extends AbstractGameObject implements Terrain {

    private static final String ID = "Water";

    @Override
    public Optional<Set<Ability>> getRequiredAbilities() {
        final Set<Ability> required = new HashSet<>();
        required.add(WalkOnWaterAbility.getWalkOnWaterAbility());
        return Optional.of(required);
    }

    @Override
    public String getId() {
        return ID;
    }
    
    @Override
    public String getDescription() {
        return ID; // POI DA SISTEMARE, MAGARI CON DESCRIZIONE DEL TERRENO E DELLE SUE CARATTERISTICHE
        }

}
