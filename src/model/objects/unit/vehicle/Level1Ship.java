package model.objects.unit.vehicle;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import model.CostImpl;
import model.objects.abilities.Ability;
import model.objects.abilities.WalkOnWaterAbility;
import model.objects.unit.Unit;
import model.objects.unit.UnitType;

/**
 * Vehicle Ship level 1.
 *
 */
public class Level1Ship extends VehicleImpl {

    private static final String NAME = "Ship level 1";
    private static final int STRENGTH = 10;
    private static final int HP = 10;
    private static final int MOV_RANGE = 1;
    private static final int ATT_RANGE = 3;
    private static final int POSSIBLE_ATT = 1;
    private static final boolean CAN_MOVE_AFTER_ATTACK = false;
    private static final boolean MOVE_ON_KILL = false;

    /**
     * Level1Ship constructor.
     * 
     * @param passenger is the unit that ride the vehicle.
     */
    public Level1Ship(final Optional<Unit> passenger) {
        super(NAME, STRENGTH, HP, MOV_RANGE, ATT_RANGE, POSSIBLE_ATT, CAN_MOVE_AFTER_ATTACK,
                MOVE_ON_KILL, new CostImpl(), new CostImpl(), passenger, Arrays.asList(UnitType.values()));
    }

    /** {@inheritDoc} **/
    @Override
    public Set<Ability> getAbilities() {
        return new HashSet<Ability>(Arrays.asList(WalkOnWaterAbility.getWalkOnWaterAbility()));
    }

}
