package model.player.skilltree;

import java.lang.reflect.InvocationTargetException;
import java.util.Optional;

import model.Cost;
import model.objects.unit.Level1Unit;
import model.objects.unit.Unit;
import model.objects.unit.vehicle.Vehicle;
import model.player.Player;

/**
 * livello delle barche.
 *
 */
public class ShipLevel extends LevelAttribute<Vehicle> {

    private static final String ATTRIBUTE_NAME = "Ship level increase: unlock ";
    private static final String WHITELIST_PACKAGE = "model.objects.unit.vehicle";
    private static final String CLASSES_IMPLEMENTING = "model.objects.unit.vehicle.Vehicle";
    private static final String FILTER_START = "model.objects.unit.vehicle.Level";
    private static final String FILTER_END = "Ship";
    private static final int INITIAL_LEVEL = 0;

    /**
     * ShipLevel constructor.
     * 
     */
    public ShipLevel() {
        super(INITIAL_LEVEL, WHITELIST_PACKAGE, CLASSES_IMPLEMENTING, FILTER_START, FILTER_END);
    }

    /**
     * TODO; .
     * 
     * @param 
     * @return 
     */
    protected Optional<Vehicle> getObject(final int level) {
        return getShipWithPassenger(level, Optional.empty());
    }

    private Optional<Vehicle> getShipWithPassenger(final int level, final Optional<Unit> passenger) {
        try {
            return Optional.of((Vehicle) Class.forName(objectClasses.get(level)).getConstructor(Optional.class)
                    .newInstance(passenger));
        } catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException
                | NoSuchMethodException | SecurityException | ClassNotFoundException | IndexOutOfBoundsException e) {
            return Optional.empty();
        }
    }

    /** {@inheritDoc} **/
    @Override
    public Cost getCost() {
        return this.getNewObject().get().getUnlockCost();
    }

    /** {@inheritDoc} **/
    @Override
    public String getAttributeName() {
        return ATTRIBUTE_NAME + "level " + (currentValue + 2) + " ship";
    }

    /**
     * 
     * @param passenger
     * @return
     */
    public Vehicle getActualShip(final Unit passenger) {
        return getShipWithPassenger(currentValue, Optional.of(passenger)).get();
    }

}
