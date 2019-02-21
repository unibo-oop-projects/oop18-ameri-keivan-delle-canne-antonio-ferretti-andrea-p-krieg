package model.objects;
import model.objects.unit.Unit;

public interface VehicleProducer extends Structure {
    /**
     * @param unit the unit to put in the vehicle
     * @return the vehicle produced with the pg inside
     */
    Vehicle getVehicle(Unit unit);
}
