package model.objects.structures;

import java.util.List;
import java.util.Optional;

import model.objects.AbstractGameObject;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import model.objects.unit.vehicle.Vehicle;
import model.player.Player;
import model.player.skilltree.ShipLevel;
import model.player.skilltree.SkillTreeAttribute;

/**
 * The VehicleProducer that produces ships.
 */
public class Harbor extends AbstractGameObject implements VehicleProducer {

    private static final String TERRAIN = "Water";

    /** {@inheritDoc} **/
    @Override
    public Vehicle getVehicle(final Unit unit) {
        final List<SkillTreeAttribute> attributes = unit.getOwner().get().getSkillTree().getAllAttributes();
        if (attributes.stream().filter(a -> a instanceof ShipLevel).findFirst().isPresent()) {
            return ((ShipLevel) (attributes.stream().filter(a -> a instanceof ShipLevel).findFirst().get()))
                    .getActualShip(unit);
        } else {
            throw new IllegalStateException();
        }
    }

    /** {@inheritDoc} **/
    @Override
    public boolean canBeBuilt(final Terrain terrain) {
        return terrain.getId().equals(TERRAIN);
    }

    /** {@inheritDoc} **/
    @Override
    public String getDescription() {
        return "Harbor\n" + super.getOwnerName();
    }

    // TODO: to be removed (harbor doesn't have to extend AbstractGameObject but has
    // to implements a new Interface Neutral (prob.))

    /** {@inheritDoc} **/
    @Override
    public void initiateConquer(final Player player) {
    }

    /** {@inheritDoc} **/
    @Override
    public void endConquer() {
//TODO: VUOTO.
    }

    /** {@inheritDoc} **/
    @Override
    public Optional<Player> getConqueror() {
        return Optional.empty();
    }

}
