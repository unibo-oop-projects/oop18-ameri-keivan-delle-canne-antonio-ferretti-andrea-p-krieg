package model.objects.structures;

import model.objects.unit.Unit;

/**
 * City.
 */
public interface City extends ResourceProducer {

    // VEDERE COME SCEGLIERE QUALE UNITA' CREARE
    /**
     * @param unitLevel unit level.
     * @return unit.
     */
    Unit createUnit(int unitLevel);

    /**
     * numero delle possibili unità creabili.
     * 
     * @return numero.
     */
    int getPossibleUnit();
}
