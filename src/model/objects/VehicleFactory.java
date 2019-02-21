package model.objects;

import model.objects.unit.Unit;

public interface VehicleFactory {
    /**
     * 
     * @param pg to be put on the vehicle
     * @return the vehicle containing the pg
     * @throws IllegalArgumentException if pg is a Vehicle
     */
    Vehicle vehicleFromPg(Unit pg);
}
