package model.objects.unit.vehicle;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import model.objects.abilities.Ability;
import model.objects.unit.Unit;
import model.objects.unit.UnitImpl;
import model.objects.unit.UnitType;
import model.player.Player;
import model.resources.Resource;

/**
 * implementazione veicoli.
 *
 */
public class VehicleImpl extends UnitImpl implements Vehicle {

    private final Unit passenger;
    private final List<UnitType> passengerTypesAccept;

    /**
     * VehicleImpl constructor.
     * 
     * @param owner                vehicle's owner.
     * @param name                 vehicle's name.
     * @param strength             vehicle's strength.
     * @param initialHp            vehicle's initial life.
     * @param moveRange            vehicle's movement range.
     * @param attackRange          vehicle's attack range.
     * @param possibleAttack       vehicle's possible attack in a turn.
     * @param canMoveAfterAttack   if the unit can move after he has attacked
     *                             someone.
     * @param moveOnKill           if the unit kills the opponent, he moves in the
     *                             opponent's cell.
     * @param vehicleCost          vehicle's cost.
     * @param vehicleUnlockCost    vehicle's unlock cost. If empty is already
     *                             unlock.
     * @param passenger            vehicle's passenger.
     * @param passengerTypesAccept list of UnitTypes that represent who can ride
     *                             that vehicle.
     */
    public VehicleImpl(final Player owner, final String name, final int strength, final int initialHp,
            final int moveRange, final int attackRange, final int possibleAttack, final boolean canMoveAfterAttack,
            final boolean moveOnKill, final Optional<Map<Resource, Integer>> vehicleCost,
            final Optional<Map<Resource, Integer>> vehicleUnlockCost, final Unit passenger,
            final List<UnitType> passengerTypesAccept) {
        super(owner, name, strength, initialHp, moveRange, attackRange, possibleAttack, canMoveAfterAttack, moveOnKill,
                vehicleCost, vehicleUnlockCost);
        this.passenger = passenger;
        this.passengerTypesAccept = passengerTypesAccept;
    }

    /**{@inheritDoc}**/@Override
    public Unit getPassenger() {
        return this.passenger;
    }

    /**{@inheritDoc}**/@Override
    public List<UnitType> getPassengerTypesAccept() {
        return this.passengerTypesAccept;
    }

}
