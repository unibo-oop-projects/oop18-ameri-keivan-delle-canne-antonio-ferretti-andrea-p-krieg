package model.objects.structures;
import model.objects.Vehicle;
import model.objects.unit.Unit;

/**
 * Models a Structure responsible of the production of vehicles.
 */
public interface VehicleProducer extends Structure {
    /**
     * @param unit the unit to put in the vehicle
     * 
     * @return the vehicle produced with the pg inside
     */
    Vehicle getVehicle(Unit unit);
}
