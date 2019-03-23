package model.objects.structures;

import java.util.Optional;

import model.objects.AbstractGameObject;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import model.objects.unit.vehicle.Level1Ship;
import model.objects.unit.vehicle.Vehicle;
import model.player.Player;

/**
 * The VehicleProducer that produces ships.
 */
public class Harbor extends AbstractGameObject implements VehicleProducer {

    private static final String TERRAIN = "Water";

    @Override
    public Vehicle getVehicle(final Unit unit) {
        return new Level1Ship(unit.getOwner().get(), unit);
    }

    @Override
    public boolean canBeBuilt(final Terrain terrain) {
        return terrain.getId().equals(TERRAIN);
    }

    @Override
    public String getDescription() {
        return "Harbor\n" + super.getOwnerName();
    }

    // TODO: to be removed (harbor doesn't have to extend AbstractGameObject but has
    // to implements a new Interface Neutral (prob.))

    @Override
    public void initiateConquer(final Player player) {
    }

    @Override
    public void endConquer() {

    }

    @Override
    public Optional<Player> getConqueror() {
        return Optional.empty();
    }

}
