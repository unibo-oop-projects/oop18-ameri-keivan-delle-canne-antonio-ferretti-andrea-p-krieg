package model.objects.buildings;

import model.objects.unit.Unit;

/**
 * City.
 */
public interface City extends ResourceProducer {

    //VEDERE COME SCEGLIERE QUALE UNITA' CREARE
    /**
     * 
     * @return unit.
     */
    Unit crateUnit(int unitLevel);
    
    /**
     * numero delle possibili unità creabili.
     * @return numero.
     */
    int getPossibleUnit();
}
