package model.player.skilltree;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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
public class UnitLevel extends LevelAttribute<Unit> implements SkillTreeAttribute{

    private static final String ATTRIBUTE_NAME = "Unit level increase: unlock ";
    private final Player owner;

    /**
     * UnitLevel constructor.
     * 
     * @param owner of the skillTree;
     */
    public UnitLevel(final Player owner) {
        super(ATTRIBUTE_NAME, 2);       //TODO current level dinamico: in base alle unità.
        this.owner = owner;
//        while(getUnit(currentLevel++).isPresent() && !getUnit(currentLevel).get().getUnlockUnitCost().getCost().isPresent()) {
//            currentLevel++;
//        }
    }

    protected List<String> getObjectClasses() {
        try (ScanResult scanResult = new ClassGraph().enableAllInfo().whitelistPackages("model.objects.unit").scan()) {
            ClassInfoList widgetClasses = scanResult.getClassesImplementing("model.objects.unit.Unit");
            List<String> widgetClassNames = widgetClasses.getNames().stream()
                    .filter(s -> s.contains("model.objects.unit.Level")).collect(Collectors.toList());
            return widgetClassNames;
        }
    }

    protected Optional<Unit> getObject(final int level) {
        try {
            return Optional.of(
                    (Unit) Class.forName(getObjectClasses().get(level)).getConstructor(Player.class).newInstance(owner));
        } catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException
                | NoSuchMethodException | SecurityException | ClassNotFoundException | IndexOutOfBoundsException e) {
            return Optional.empty();
        }
    }

    /**
     * @return all possible unit that the player can create.
     */
    public List<Unit> getPossibleUnit() {
        final List<Unit> unitList = new LinkedList<>();
        for (int i = 0; i <= getCurrentLevel(); i++) {
            if (getObject(i).isPresent()) {
                unitList.add(getObject(i).get());
            } else {
                throw new IllegalStateException();
            }
        }
        return unitList;
    }

}
