package model.objects;

public interface VehicleProducer extends Structure {
    /**
     * @param the pg to put in the vehicle
     * @return the vehicle produced with the pg inside
     */
    Vehicle getVeicle(Unit pg);
}
