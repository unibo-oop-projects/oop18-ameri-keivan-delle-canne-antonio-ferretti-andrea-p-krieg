package model.objects;

public interface VehicleProducer extends Structure {
    /**
     * @param pg the pg to be put in the vehicle
     * @return the vehicle produced with the pg inside
     */
    Vehicle getVeicle(Pg pg);
}
