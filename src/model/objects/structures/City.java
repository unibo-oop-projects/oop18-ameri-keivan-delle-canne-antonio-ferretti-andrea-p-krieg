package model.objects.structures;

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
    Unit createUnit();
}
