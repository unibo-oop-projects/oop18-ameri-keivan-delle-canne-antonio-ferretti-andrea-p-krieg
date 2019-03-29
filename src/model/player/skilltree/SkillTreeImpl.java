package model.player.skilltree;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import model.player.Player;

/**
 * skillTree, gestirà: unità creabili. boost risorse. incremento popolazione e
 * difesa della capitale. FORNIRE DOC DI CLASSGRAPH
 * 
 * - upergrade unit; - aumento livello capitale ( defesa e popolazione ); -
 * aumento livello barca. - sblocco barca(opzionale); - boost estrazione;
 */
public class SkillTreeImpl implements SkillTree {

    private List<SkillTreeAttribute> attributes; // TODO può essere meno pasante tenere questo campo, ma ci sono
                                                 // ripetizioni.
    private final Player owner;

    /**
     * skilltree constructor.
     * 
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
                    if (!Modifier.isAbstract(Class.forName(s).getModifiers())) {
                        attributes.add(
                                (SkillTreeAttribute) Class.forName(s).getConstructor(Player.class).newInstance(owner));
                    }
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
        return this.attributes.stream().filter(attribute -> attribute.canUpgrade()).collect(Collectors.toList());
    }

}
