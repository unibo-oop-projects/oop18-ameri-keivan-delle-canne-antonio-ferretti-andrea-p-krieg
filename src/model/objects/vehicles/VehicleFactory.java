package model.objects.vehicles;

import model.objects.unit.Unit;

/**
 * The factory to produce vehicles.
 */
public interface VehicleFactory {
    /**
     * @param unit to be put on the vehicle
     * 
     * @return the vehicle containing the unit
     * 
     * @throws IllegalArgumentException if unit is a Vehicle
     */
    Vehicle vehicleFromPg(Unit unit);
}
