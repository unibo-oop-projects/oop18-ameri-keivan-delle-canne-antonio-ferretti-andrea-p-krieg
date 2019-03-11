package model.player;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import model.objects.unit.Unit;

// FORSE DA METTERE VISIBILE SOLO DA PACKAGE
/**
 * skillTree, gestirà: unità creabili. boost risorse. incremento popolazione e
 * difesa della capitale.
 */
public class SkillTreeImpl implements SkillTree {

    private static final int INITIAL_UNIT_LEVEL = 2;

    private int unitLevel;
    private final Player owner;

    /**
     * 
     * @param owner dello skilltree.
     */
    public SkillTreeImpl(final Player owner) {
        this.unitLevel = INITIAL_UNIT_LEVEL;
        this.owner = owner;
    }

    @Override
    public boolean canIncreaseUnitLevel(final int gold, final int wood) {
        return false;
    }

    @Override
    public void increaseUnitLevel() {
        this.unitLevel++;
    }

    private List<String> getUnitsClasses() {
        try (ScanResult scanResult = new ClassGraph().enableAllInfo().whitelistPackages("model.objects.unit").scan()) {
            ClassInfoList widgetClasses = scanResult.getClassesImplementing("model.objects.unit.Unit");
            List<String> widgetClassNames = widgetClasses.getNames();
            widgetClassNames.remove("model.objects.unit.UnitImpl");
            return widgetClassNames;
        }
    }

    @Override
    public List<Unit> getPossibleUnit() {
        final List<String> possibleUnitClass = getUnitsClasses().stream()
                .filter(s -> getUnitsClasses().indexOf(s) < unitLevel).collect(Collectors.toList()); // FORSE TROPPO
                                                                                                     // PESANTE; SISTEMA
        final List<Unit> unitList = new LinkedList<>();
        possibleUnitClass.forEach(s -> {
            try {
                unitList.add((Unit) Class.forName(s).getConstructor(Player.class).newInstance(owner));
            } catch (InstantiationException | IllegalAccessException | IllegalArgumentException
                    | InvocationTargetException | NoSuchMethodException | SecurityException
                    | ClassNotFoundException e) {
                e.printStackTrace();
            }
        });
        return unitList;
    }

}
