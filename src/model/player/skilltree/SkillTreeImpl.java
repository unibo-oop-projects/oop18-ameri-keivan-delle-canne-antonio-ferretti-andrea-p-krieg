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
 */
public class SkillTreeImpl implements SkillTree {

    private List<SkillTreeAttribute> attributes; // TODO può essere meno pasante tenere questo campo, ma ci sono
                                                 // ripetizioni.

    /**
     * Constructor.
     */
    public SkillTreeImpl() {
        this.attributes = getAttributes();
    }

    private static <X> List<X> defend(final List<X> list) {
        return new LinkedList<X>(list);
    }

    private List<SkillTreeAttribute> getAttributes() {
        try (ScanResult scanResult = new ClassGraph().enableAllInfo()
                .whitelistPackages(this.getClass().getPackage().getName()).scan()) {
            ClassInfoList widgetClasses = scanResult
                    .getClassesImplementing(this.getClass().getPackage().getName() + ".SkillTreeAttribute");
            List<String> widgetClassNames = widgetClasses.getNames();
            final List<SkillTreeAttribute> attributes = new LinkedList<>();
            widgetClassNames.forEach(s -> {
                try {
                    if (!Modifier.isAbstract(Class.forName(s).getModifiers())) {
                        attributes.add((SkillTreeAttribute) Class.forName(s).getConstructor().newInstance());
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
    public List<SkillTreeAttribute> getAllAttributes() {
        return defend(this.attributes);
    }

    /** {@inheritDoc} **/
    @Override
    public List<SkillTreeAttribute> getUpgradebleAttributes() {
        return defend(this.attributes.stream().filter(attribute -> attribute.canUpgrade()).collect(Collectors.toList()));
    }

    /** {@inheritDoc} **/
    @Override
    public void upgradeAttribute(final SkillTreeAttribute attribute) {
        final List<SkillTreeAttribute> upgradeble = getUpgradebleAttributes();
        if (upgradeble.contains(attribute)) {
            upgradeble.get(upgradeble.indexOf(attribute)).upgrade();
        }
    }

}
