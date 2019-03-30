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
    private final Player owner;

    /**
     * ShipLevel constructor.
     * 
     * @param owner of the skillTree;
     */
    public ShipLevel(final Player owner) {
        super(INITIAL_LEVEL, WHITELIST_PACKAGE, CLASSES_IMPLEMENTING, FILTER_START, FILTER_END);
        this.owner = owner;
    }

    /**TODO
     * .
     * 
     * @param level .
     * @return .
     */
    protected Optional<Vehicle> getObject(final int level) {
        try {
            return Optional.of((Vehicle) Class.forName(objectClasses.get(level)).getConstructor(Unit.class)
                    .newInstance(new Level1Unit(owner))); // TODO SISTEMARE questo level1Unit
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
        return ATTRIBUTE_NAME + "level " + currentValue + 2 + " ship";
    }

    /**
     * @return actual ship.
     */
    public Vehicle getActualShip() {
        return getObject(currentValue).get();
    }

}
