package model.objects.structures;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Optional;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import model.objects.AbstractGameObject;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import model.objects.unit.UnitImpl;
import model.player.Player;
import model.races.Race;
import model.resources.Population;
import model.resources.Resource;

/**
 * NOTA: SISTEMARE TUTTI QUEI METODI COME GETRESOURCE CON UN CLASSE ASTRATTA
 * COMUNQ A TUTTE LE RISORSE city.
 *
 */
public class CityImpl extends AbstractGameObject implements City {

    private static final int POPULATION = 10;

    private final Resource resource;

    /**
     * constructor.
     * 
     * @param player giocatore.
     */
    public CityImpl(final Optional<Player> player) {
        this.resource = new Population();
        if (player.isPresent()) {
            setOwner(player.get());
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
    public boolean canBeBuilt(final Terrain terrain) {
        return true;
    }

    @Override // Poi prenderle dallo skillTree
    public Unit createUnit(final int unitLevel) {
        final List<Unit> possibleUnit;
        if (getOwner().isPresent()) {
            possibleUnit = getOwner().get().getSkillTree().getPossibleUnit();
            if (possibleUnit.size() > unitLevel) {
                return possibleUnit.get(unitLevel);
            } else {
                throw new IndexOutOfBoundsException();
            }
        } else {
            throw new IllegalStateException();
        }
    }

    @Override
    public String getDescription() {
        return "City" + "\nOwner: " + getOwnerName();
    }

    @Override
    public boolean hasComplexDescription() {
        return true;
    }

    @Override
    public boolean canCreateThisUnit(final int unitLevel) { //DA MODIFICARE
        return getOwner().isPresent() ? (getOwner().get().getSkillTree().getPossibleUnit().size() < unitLevel)
                : false;
    }
}
