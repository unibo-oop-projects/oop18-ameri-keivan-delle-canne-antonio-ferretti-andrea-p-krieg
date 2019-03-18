package model.player;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import model.objects.unit.Unit;
import model.resources.Resource;

/**
 * skillTree, gestirà: unità creabili. boost risorse. incremento popolazione e
 * difesa della capitale.    FORNIRE DOC DI CLASSGRAPH
 */
public class SkillTreeImpl implements SkillTree {

    private static final int INITIAL_UNIT_LEVEL = 7;                    //POI DA TOGLIERE E SETTARLO IN BASE ALLE UNITa SENZA COSTI DI SBLOCCO
    private static final int INITIAL_CAPITAL_POP_BOOST = 0;
    private static final double INITIAL_CAPITAL_DEFENSE_BOOST = 1;

    private int unitLevel;
    private int capitalPopBoost;
    private double capitalDefBoost;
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
    public boolean canIncreaseUnitLevel(Map<Resource, Integer> boostMap) {
        return true;
    }

    @Override
    public void increaseUnitLevel() {
        this.unitLevel++;
    }

    private List<String> getUnitsClasses() {
        try (ScanResult scanResult = new ClassGraph().enableAllInfo().whitelistPackages("model.objects.unit").scan()) {
            ClassInfoList widgetClasses = scanResult.getClassesImplementing("model.objects.unit.Unit");
            List<String> widgetClassNames = widgetClasses.getNames()
                                                         .stream()
                                                         .filter(s -> s.contains("model.objects.unit.Level"))
                                                         .collect(Collectors.toList());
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

    @Override
    public boolean canIncreaseCapitalPopBoost(Map<Resource, Integer> boostMap) {
        return true;
    }

    @Override
    public void increaseCapitalPopulation() {
        this.capitalPopBoost++;
    }

    @Override
    public double getCapitalPopBoost() {
        return this.getCapitalPopBoost();
    }

//    @Override
//    public boolean canIncreaseCapitalDefBoost(Map<Resource, Integer> boostMap) {
//        // TODO Auto-generated method stub
//        return false;
//    }
//
//    @Override
//    public void increaseCapitalDefense() {
//        // TODO Auto-generated method stub
//        
//    }
//
//    @Override
//    public double getCapitalPopDefense() {
//        // TODO Auto-generated method stub
//        return 0;
//    }

}
