package model.objects.unit.vehicle;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import model.CostImpl;
import model.objects.abilities.Ability;
import model.objects.abilities.WalkOnWaterAbility;
import model.objects.unit.Unit;
import model.objects.unit.UnitType;
import model.resources.Gold;
import model.resources.Resource;
import model.resources.Wood;

/**
 * The level2Ship, is a ship and it is similar to Level1Ship, but it has more
 * movement range, more hp and it has an upgrade cost.
 */
public class Level2Ship extends VehicleImpl {

    private static final String NAME = "Ship level 2";
    private static final int STRENGTH = 10;
    private static final int HP = 15;
    private static final int MOV_RANGE = 2;
    private static final int ATT_RANGE = 3;
    private static final int POSSIBLE_ATT = 1;
    private static final boolean CAN_MOVE_AFTER_ATTACK = false;
    private static final boolean MOVE_ON_KILL = false;
    private static final int UNLOCK_GOLD_COST = 500;
    private static final int UNLOCK_WOOD_COST = 500;

    /**
     * Level2Ship constructor.
     * 
     * @param passenger is the unit that ride the vehicle.
     */
    public Level2Ship(final Optional<Unit> passenger) {
        super(NAME, STRENGTH, HP, MOV_RANGE, ATT_RANGE, POSSIBLE_ATT, CAN_MOVE_AFTER_ATTACK, MOVE_ON_KILL,
                new CostImpl(), new CostImpl(mapOfUnlockCost()), passenger, Arrays.asList(UnitType.values()));
    }

    private static Map<Resource, Integer> mapOfUnlockCost() {
        final Map<Resource, Integer> map = new HashMap<>();
        map.put(new Gold(), UNLOCK_GOLD_COST);
        map.put(new Wood(), UNLOCK_WOOD_COST);
        return map;
    }

    /** {@inheritDoc} **/
    @Override
    public Set<Ability> getAbilities() {
        return new HashSet<Ability>(Arrays.asList(WalkOnWaterAbility.getWalkOnWaterAbility()));
    }

}
