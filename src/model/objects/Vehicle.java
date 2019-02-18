package model.objects;

//se no muoversi, se terreno adiacente è terreno su cui può muoversi, ok(scendere dal veicolo).
/**
 * A wrapper for a Pg that modifies it's capabilities.
 * A Pg can only be on one vehicle at a time, vehicles can't ride vehicles.
 * A vehicle can only contain one Pg.
 */
public interface Vehicle extends Pg {

    /**
     * 
     * @return the pg on the vehicle
     */
    Pg getRidingPg();

}
