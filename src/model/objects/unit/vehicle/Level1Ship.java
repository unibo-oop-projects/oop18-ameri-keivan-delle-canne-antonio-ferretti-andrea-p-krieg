package model.objects.unit.vehicle;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import model.objects.abilities.Ability;
import model.objects.abilities.WalkOnWaterAbility;
import model.objects.unit.Unit;
import model.objects.unit.UnitType;
import model.player.Player;
import model.resources.Resource;

/**
 * Vehicle Ship level 1
 *
 */
public class Level1Ship extends VehicleImpl {

    private static final String NAME = "Ship";
    private static final int STRENGTH = 10;
    private static final int HP = 10;
    private static final int MOV_RANGE = 1;
    private static final int ATT_RANGE = 3;
    private static final int POSSIBLE_MOV = 1;
    private static final int POSSIBLE_ATT = 1;
    private static final int GOLD_COST = 0;
    private static final int WOOD_COST = 0;
    private static final int POPULATION_COST = 0;

    public Level1Ship(final Player owner, final Unit passenger) {
        super(owner, NAME, STRENGTH, HP, MOV_RANGE, ATT_RANGE, POSSIBLE_MOV, POSSIBLE_ATT, false, Optional.empty(),
                Optional.empty(), passenger, Arrays.asList(UnitType.values()));
    }

    @Override
    public Set<Ability> getAbilities() {
        return new HashSet<Ability>(Arrays.asList(WalkOnWaterAbility.getWalkOnWaterAbility()));
    }

}
