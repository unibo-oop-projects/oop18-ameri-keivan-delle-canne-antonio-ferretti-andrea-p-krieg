package model.player.skilltree;

import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import model.objects.unit.Level1Unit;
import model.objects.unit.Unit;
import model.objects.unit.vehicle.Vehicle;
import model.player.Player;

/**
 * livello delle barche.
 *
 */
public class ShipLevel extends LevelAttribute<Vehicle> implements SkillTreeAttribute {

    private static final String ATTRIBUTE_NAME = "Ship level increase: unlock ";
    private final Player owner;

    /**
     * ShipLevel constructor.
     * 
     * @param owner of the skillTree;
     */
    public ShipLevel(final Player owner) {
        super(ATTRIBUTE_NAME, 0);
        this.owner = owner;
    }

    /**.
     * @param level .
     * @return .
     */
    protected Optional<Vehicle> getObject(final int level) {
        try {
            return Optional.of((Vehicle) Class.forName(getObjectClasses().get(level)).getConstructor(Unit.class)
                    .newInstance(new Level1Unit(owner))); // TODO SISTEMARE questo level1Unit
        } catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException
                | NoSuchMethodException | SecurityException | ClassNotFoundException | IndexOutOfBoundsException e) {
            return Optional.empty();
        }
    }

    /**.
     * @return .
     */
    protected List<String> getObjectClasses() {
        try (ScanResult scanResult = new ClassGraph().enableAllInfo().whitelistPackages("model.objects.unit.vehicle")
                .scan()) {
            ClassInfoList widgetClasses = scanResult.getClassesImplementing("model.objects.unit.vehicle.Vehicle");
            List<String> widgetClassNames = widgetClasses.getNames().stream()
                    .filter(s -> s.contains("model.objects.unit.vehicle.Level")).collect(Collectors.toList()); // TODO
                                                                                                               // da
            // sistemare.
            // anzichè in
            // base a level
            // prender in
            // base a ship.
            return widgetClassNames;
        }
    }

    /**
     * @return all possible unit that the player can create.
     */
    public Vehicle getActualShip() {
        return getObject(getCurrentLevel()).get();
    }

}
