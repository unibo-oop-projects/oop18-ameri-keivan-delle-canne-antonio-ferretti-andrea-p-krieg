package model.objects;

public interface VehicleFactory {
    /**
     * 
     * @param pg to be put on the vehicle
     * @return the vehicle containing the pg
     * @throws IllegalArgumentException if pg is a Vehicle
     */
    Vehicle vehicleFromPg(Pg pg);
}
