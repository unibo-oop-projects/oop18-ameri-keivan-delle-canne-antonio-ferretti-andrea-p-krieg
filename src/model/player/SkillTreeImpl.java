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
 * difesa della capitale. FORNIRE DOC DI CLASSGRAPH
 * 
 * - upergrade unit; - aumento livello capitale ( defesa e popolazione ); -
 * aumento livello barca. - sblocco barca(opzionale); - boost estrazione;
 */
public class SkillTreeImpl implements SkillTree {

    private final List<SkillTreeAttribute> attributes;
    private final Player owner;

    /**
     * skilltree constructor.
     * @param owner of the skilltree.
     */
    public SkillTreeImpl(final Player owner) {
        this.owner = owner;
        this.attributes = getAllAttributes();
    }

    private List<SkillTreeAttribute> getAllAttributes() {
        try (ScanResult scanResult = new ClassGraph().enableAllInfo()
                .whitelistPackages(this.getClass().getPackage().getName()).scan()) {
            ClassInfoList widgetClasses = scanResult
                    .getClassesImplementing(this.getClass().getPackage().getName() + ".SkillTreeAttribute");
            List<String> widgetClassNames = widgetClasses.getNames();
            final List<SkillTreeAttribute> attributes = new LinkedList<>();
            widgetClassNames.forEach(s -> {
                try {
                    attributes
                            .add((SkillTreeAttribute) Class.forName(s).getConstructor(Player.class).newInstance(owner));
                } catch (InstantiationException | IllegalAccessException | IllegalArgumentException
                        | InvocationTargetException | NoSuchMethodException | SecurityException
                        | ClassNotFoundException e) {
                    e.printStackTrace();
                }
            });

            return attributes;
        }
    }

    /** {@inheritDoc} **/
    @Override
    public List<SkillTreeAttribute> getAttributes() {
        return this.attributes;
    }

//    private static final int INITIAL_UNIT_LEVEL = 7;                    //POI DA TOGLIERE E SETTARLO IN BASE ALLE UNITa SENZA COSTI DI SBLOCCO
//
//    private int unitLevel;
//    private final Player owner;
//
//    /**
//     * 
//     * @param owner dello skilltree.
//     */
//    public SkillTreeImpl(final Player owner) {
//        this.unitLevel = INITIAL_UNIT_LEVEL;
//        this.owner = owner;
//    }
//
//    /**{@inheritDoc}**/@Override
//    public boolean canIncreaseUnitLevel(Map<Resource, Integer> boostMap) {
//        return true;
//    }
//
//    /**{@inheritDoc}**/@Override
//    public void increaseUnitLevel() {
//        this.unitLevel++;
//    }
//
//    private List<String> getUnitsClasses() {
//        try (ScanResult scanResult = new ClassGraph().enableAllInfo().whitelistPackages("model.objects.unit").scan()) {
//            ClassInfoList widgetClasses = scanResult.getClassesImplementing("model.objects.unit.Unit");
//            List<String> widgetClassNames = widgetClasses.getNames()
//                                                         .stream()
//                                                         .filter(s -> s.contains("model.objects.unit.Level"))
//                                                         .collect(Collectors.toList());
//            return widgetClassNames;
//        }
//    }
//
//    /**{@inheritDoc}**/@Override
//    public List<Unit> getPossibleUnit() {
//        final List<String> possibleUnitClass = getUnitsClasses().stream()
//                .filter(s -> getUnitsClasses().indexOf(s) < unitLevel).collect(Collectors.toList()); // FORSE TROPPO
//                                                                                                     // PESANTE; SISTEMA
//        final List<Unit> unitList = new LinkedList<>();
//        possibleUnitClass.forEach(s -> {
//            try {
//                unitList.add((Unit) Class.forName(s).getConstructor(Player.class).newInstance(owner));
//            } catch (InstantiationException | IllegalAccessException | IllegalArgumentException
//                    | InvocationTargetException | NoSuchMethodException | SecurityException
//                    | ClassNotFoundException e) {
//                e.printStackTrace();
//            }
//        });
//        return unitList;
//    }
//
//    /**{@inheritDoc}**/@Override
//    public boolean canIncreaseCapitalPopBoost(Map<Resource, Integer> boostMap) {
//        return true;
//    }
//
//    /**{@inheritDoc}**/@Override
//    public void increaseCapitalPopulation() {
//        this.capitalPopBoost++;
//    }
//
//    /**{@inheritDoc}**/@Override
//    public double getCapitalPopBoost() {
//        return this.getCapitalPopBoost();
//    }

//    /**{@inheritDoc}**/@Override
//    public boolean canIncreaseCapitalDefBoost(Map<Resource, Integer> boostMap) {
//        // TODO Auto-generated method stub
//        return false;
//    }
//
//    /**{@inheritDoc}**/@Override
//    public void increaseCapitalDefense() {
//        // TODO Auto-generated method stub
//        
//    }
//
//    /**{@inheritDoc}**/@Override
//    public double getCapitalPopDefense() {
//        // TODO Auto-generated method stub
//        return 0;
//    }

}
