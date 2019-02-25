package model.objects.structures;
import model.objects.Vehicle;
import model.objects.unit.Unit;

public interface VehicleProducer extends Structure {
    /**
<<<<<<< HEAD
     * @param pg the pg to be put in the vehicle
=======
     * @param unit the unit to put in the vehicle
>>>>>>> 82fbf3c9f66dab54a92ee21fe38b6d4051d24040
     * @return the vehicle produced with the pg inside
     */
    Vehicle getVehicle(Unit unit);
}
