package model.objects.structures;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Optional;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import model.player.Player;
import model.resources.Population;
import model.resources.Resource;

/**
 * NOTA: SISTEMARE TUTTI QUEI METODI COME GETRESOURCE CON UN CLASSE ASTRATTA COMUNQ A TUTTE LE RISORSE
 * city.
 *
 */
public class CityImpl extends AbstractResourceProducer implements City {

    private static final int POPULATION = 10;

    private Optional<Player> owner;
    private final Resource resource;

    /**
     * constructor.
     * 
     * @param player giocatore.
     */
    public CityImpl(final Optional<Player> player) {
        super(new Population());
        this.resource = new Population();
        this.owner = player;
    }

    @Override
    public Optional<Player> getOwner() {
        return this.owner;
    }

    @Override
    public void setOwner(final Player player) {
        this.owner = Optional.of(player);
    }

    @Override
    public void removeOwner() {
        this.owner = Optional.empty();
    }

    public int getPossibleUnit() {
        return getUnitsClasses().size();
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
    public int getQuantity() {
        return POPULATION;
    }

    @Override
    public Resource getResource() {
        return this.resource;
    }

    @Override
    public boolean isOver() {
        return false;
    }

    @Override
    public Optional<Integer> getLifeTime() {
        return Optional.empty();
    }

    @Override
    public boolean canBeBuilt(final Terrain terrain) {
        return false;
    }

    @Override
    public Unit createUnit(final int unitLevel) {
        final List<String> widgetClassNames = getUnitsClasses();
        final Class<?> clazz;

        try {
            clazz = Class.forName(widgetClassNames.get(unitLevel));
            final Constructor<?> ctor;

            try {
                ctor = clazz.getConstructor(String.class);
                try {
                    final Object object = ctor.newInstance(new Object[] { "POI DA TOGLIERE" });
                    owner.get().addUnit((Unit) object);
                    return (Unit) object;
                } catch (InstantiationException | IllegalAccessException | IllegalArgumentException
                        | InvocationTargetException e) {
                    throw new IllegalAccessError();
                }
            } catch (NoSuchMethodException | SecurityException e) {
                throw new IllegalAccessError();

            }
        } catch (ClassNotFoundException e) {
            throw new IllegalAccessError();
        }
        // DA SETTERLO NELLA MAPPA
        // this.map.setUnit(cords, unit);
    }

    @Override
    public int produce() {
        // TODO Auto-generated method stub
        return 0;
    }

}
