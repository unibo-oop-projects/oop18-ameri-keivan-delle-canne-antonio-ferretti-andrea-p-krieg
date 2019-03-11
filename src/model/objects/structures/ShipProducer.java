package model.objects.structures;

import model.objects.AbstractGameObject;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import model.objects.vehicles.Vehicle;

/**
 * The VehicleProducer that produces ships.
 */
public class ShipProducer extends AbstractGameObject implements VehicleProducer {

    private static final String TERRAIN = "Water";

    @Override
    public Vehicle getVehicle(final Unit unit) {
        // return new VehicleFactory
        return null;
    }

    @Override
    public boolean canBeBuilt(final Terrain terrain) {
        return true;//TODO to modify
       // return terrain.getId().equals(TERRAIN);
    }

    @Override
    public String getDescription() {
        return null;
    }

}
