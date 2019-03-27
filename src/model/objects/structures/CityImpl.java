package model.objects.structures;

import java.util.List;
import java.util.Optional;

import model.objects.AbstractGameObject;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import model.player.Player;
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
    private Optional<Player> conqueror = Optional.empty();

    /**
     * constructor.
     * 
     * @param player the player.
     */
    public CityImpl(final Optional<Player> player) {
        this.resource = new Population();
        if (player.isPresent()) {
            setOwner(player.get());
        }
    }

    /**
     * constructor.
     */
    public CityImpl() {
        this(Optional.empty());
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
    public boolean canCreateThisUnit(final int unitLevel) { // DA MODIFICARE
        return getOwner().isPresent() ? (getOwner().get().getSkillTree().getPossibleUnit().size() < unitLevel) : false;
    }

    @Override
    public void initiateConquer(final Player player) {
        this.conqueror = Optional.of(player);
    }

    @Override
    public void endConquer() {
        this.conqueror = Optional.empty();
    }

    @Override
    public Optional<Player> getConqueror() {
        return this.conqueror;
    }
}
