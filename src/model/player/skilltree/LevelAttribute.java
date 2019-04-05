package model.player.skilltree;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import model.Cost;

/**
 * classe per gli attributi che prevedono un aumento di livello.
 * 
 * @param <X> scrivere qualcosa.
 */
public abstract class LevelAttribute<X> extends SkillTreeAttributeAbstract {

    protected final List<String> objectClasses;

    /**
     * LevelAttribute constructor.
     * 
     * @param name                of the attribute.
     * @param initialLevel        is the initial level of the attribute.
     * @param whiteListPackage
     * @param classesImplementing
     * @param filterStart
     * @param filterEnd
     */
    public LevelAttribute(final int initialLevel, final String whiteListPackage, final String classesImplementing,
            final String filterStart, final String filterEnd) {
        super(initialLevel);
        this.objectClasses = getObjectClasses(whiteListPackage, classesImplementing, filterStart, filterEnd);
    }

    /** {@inheritDoc} **/
    @Override
    public boolean canUpgrade() {
        return getNewObject().isPresent();
    }

    /** {@inheritDoc} **/
    @Override
    public abstract Cost getCost();

    /** {@inheritDoc} **/
    @Override
    public abstract String getAttributeName();

    abstract Optional<X> getObject(int level); 

    /**
     * @return un optional che indice, sa è empty() che non c'è abbiamo raggiunto il
     *         livello massimo.
     */
    protected Optional<X> getNewObject() {
        return getObject(currentValue + 1);
    }

    /**
     * doc .
     * @param size  . 
     * @param filterStart .
     * @param filterEnd .
     * @return .
     */
    private List<String> getFilterList(final int size, final String filterStart, final String filterEnd) {
        return IntStream.range(0, size).mapToObj(i -> filterStart + i + filterEnd).collect(Collectors.toList());
    }

    /**
     * .
     * @param whiteListPackage .
     * @param classesImplementing .
     * @param filterStart .
     * @param filterEnd .
     * @return .
     */ 
    private List<String> getObjectClasses(final String whiteListPackage, final String classesImplementing,
            final String filterStart, final String filterEnd) {
        try (ScanResult scanResult = new ClassGraph().enableAllInfo().whitelistPackages(whiteListPackage).scan()) {
            ClassInfoList widgetClasses = scanResult.getClassesImplementing(classesImplementing);
            List<String> widgetClassNames = widgetClasses.getNames().stream()
                    .filter(s -> getFilterList(widgetClasses.size(), filterStart, filterEnd).contains(s))
                    .collect(Collectors.toList());
            return widgetClassNames;
        }
    }
}
