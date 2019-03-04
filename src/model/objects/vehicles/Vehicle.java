package model.objects.vehicles;

import model.objects.unit.Unit;

//se no muoversi, se terreno adiacente è terreno su cui può muoversi, ok(scendere dal veicolo).
/**
 * A wrapper for a unit that modifies it's capabilities.
 * A unit can only be on one vehicle at a time, vehicles can't ride vehicles.
 * A vehicle can only contain one unit.
 */
public interface Vehicle extends Unit {

    /**
     * 
     * @return the Unit on the vehicle
     */
    Unit getRidingUnit();

}
