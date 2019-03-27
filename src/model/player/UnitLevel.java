package model.player;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.stream.Collectors;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import model.objects.unit.Unit;
import model.resources.Resource;

/**
 * unit level.
 *
 */
public class UnitLevel implements SkillTreeAttribute {
    
    private static final String FREE = "Free";
    private static final String ATTRIBUTE_NAME = "Unit level increase";
    private final Player owner;
    private int currentLevel;

    public UnitLevel(final Player owner) {
        this.owner = owner; // TODO DA METTERE IN BASE ALLE UNITA' SENZA COSTO DI UPGRADE.
        this.currentLevel = 2;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getAttributeName() {
        return ATTRIBUTE_NAME;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void upgrade() {
        if (getValue() >= getUnitsClasses().size()) {
            throw new IllegalStateException();
        } else {
            this.currentLevel++;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getValue() {
        return this.currentLevel;
    }

    private List<String> getUnitsClasses() {
        try (ScanResult scanResult = new ClassGraph().enableAllInfo().whitelistPackages("model.objects.unit").scan()) {
            ClassInfoList widgetClasses = scanResult.getClassesImplementing("model.objects.unit.Unit");
            List<String> widgetClassNames = widgetClasses.getNames().stream()
                    .filter(s -> s.contains("model.objects.unit.Level")).collect(Collectors.toList());
            return widgetClassNames;
        }
    }

    public List<Unit> getPossibleUnit() {
        final List<String> possibleUnitClass = getUnitsClasses().stream()
                .filter(s -> getUnitsClasses().indexOf(s) < this.currentLevel).collect(Collectors.toList()); // TODO
                                                                                                             // FORSE
                                                                                                             // TROPPO
                                                                                                             // PESANTE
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

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Map<Resource, Integer>> getCost() {
        return getPossibleUnit().get(currentLevel).getUnlockUnitCost();
    }

    @Override
    public String getCostToString() {
        if (!getCost().isPresent()) {
            return FREE;
        } else {
            String result = "";
            boolean first = true;
            for (Entry<Resource, Integer> e : getCost().get().entrySet().stream()
                    .sorted((e1, e2) -> e1.getKey().getName().compareTo(e2.getKey().getName()))
                    .collect(Collectors.toList())) {
                if (first) {
                    result += (e.getValue() + " " + e.getKey().getName());
                    first = false;
                } else {
                    result += (", " + e.getValue() + " " + e.getKey().getName());
                }
            }
            return result;
        }
    }

}
