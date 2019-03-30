package model.player.skilltree;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import model.Cost;
import model.objects.unit.Unit;
import model.player.Player;

/**
 * unit level.
 *
 */
public class UnitLevel extends LevelAttribute<Unit> {

    private static final String ATTRIBUTE_NAME = "Unit level increase: unlock ";
    private static final String WHITELIST_PACKAGE = "model.objects.unit";
    private static final String CLASSES_IMPLEMENTING = "model.objects.unit.Unit";
    private static final String FILTER_START = "model.objects.unit.Level";
    private static final String FILTER_END = "Unit";
    private static final int INITIAL_LEVEL = 2; // TODO da sistemare
    private final Player owner;

    /**
     * ShipLevel constructor.
     * 
     * @param owner of the skillTree;
     */
    public UnitLevel(final Player owner) {
        super(INITIAL_LEVEL, WHITELIST_PACKAGE, CLASSES_IMPLEMENTING, FILTER_START, FILTER_END);
        this.owner = owner;
    }

    /**
     * 
     */
    protected Optional<Unit> getObject(final int level) {
        try {
            return Optional
                    .of((Unit) Class.forName(objectClasses.get(level)).getConstructor(Player.class).newInstance(owner));
        } catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException
                | NoSuchMethodException | SecurityException | ClassNotFoundException | IndexOutOfBoundsException e) {
            return Optional.empty();
        }
    }

    /** {@inheritDoc} **/
    @Override
    public String getAttributeName() {
        return ATTRIBUTE_NAME + getNewObject().get().getName();
    }

    /** {@inheritDoc} **/
    @Override
    public Cost getCost() {
        verify();
        return getNewObject().get().getUnlockCost();
    }

    /**
     * @return all possible unit that the player can create.
     */
    public List<Unit> getPossibleUnit() {
        return IntStream.range(0, currentValue).mapToObj(i -> getObject(i).get()).collect(Collectors.toList());
    }

}
