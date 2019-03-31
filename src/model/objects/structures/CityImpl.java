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
     * Empty constructor for neutral cities.
     */
    public CityImpl() {
        this(Optional.empty());
    }

    public int getQuantity() {
        return POPULATION;
    }

    /** {@inheritDoc} **/
    @Override
    public Resource getResource() {
        return this.resource;
    }

    /** {@inheritDoc} **/
    @Override
    public boolean canBeBuilt(final Terrain terrain) {
        return true;
    }

    // TOLTO E LO FACCIO NEL MODEL. VEDI SE CONCETUALEMENTE è GIUSTO ( nel model
    // cambio solo il pezzetto nel setUnit)
//    /**{@inheritDoc}**/@Override // Poi prenderle dallo skillTree
//    public Unit createUnit(final int unitLevel) {
//        final List<Unit> possibleUnit;
//        if (getOwner().isPresent()) {
//            possibleUnit = getOwner().get().getSkillTree().getPossibleUnit();
//            if (possibleUnit.size() > unitLevel) {
//                return possibleUnit.get(unitLevel);
//            } else {
//                throw new IndexOutOfBoundsException();
//            }
//        } else {
//            throw new IllegalStateException();
//        }
//    }

    /** {@inheritDoc} **/
    @Override
    public String getDescription() {
        return "City" + "\nOwner: " + getOwnerName();
    }

    /** {@inheritDoc} **/
    @Override
    public boolean hasComplexDescription() {
        return true;
    }

    // TOLTO COME createUnit ( non so comunque se già lo usavo prima)
//    /**{@inheritDoc}**/@Override
//    public boolean canCreateThisUnit(final int unitLevel) { // DA MODIFICARE
//        return getOwner().isPresent() && (getOwner().get().getSkillTree().getPossibleUnit().size() < unitLevel);
//    }

    /** {@inheritDoc} **/
    @Override
    public void initiateConquer(final Player player) {
        this.conqueror = Optional.of(player);
    }

    /** {@inheritDoc} **/
    @Override
    public void endConquer() {
        this.conqueror = Optional.empty();
    }

    /** {@inheritDoc} **/
    @Override
    public Optional<Player> getConqueror() {
        return this.conqueror;
    }
}
