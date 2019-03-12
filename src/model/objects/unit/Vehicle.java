package model.objects.unit;

import java.util.List;

/**
 * interfaccia del veicolo. ogni veicolo viene trattato come un'unità la quale
 * ha un passeggerò che una unità del tipo LevelUnit. ogni veicolo avrà anche
 * una lista dei tipi di passeggeri che può avere, in quanto un eventuale
 * cavallo potrà trasportare solo unità che combattono a distanza breve.
 * 
 * 
 * AMERI.
 *
 */
public interface Vehicle extends Unit {

    /**
     * @return il passeggero.
     */
    Unit getPassenger();

    /**
     * 
     * @return lista con i possibili tipi di passeggeri.
     */
    List<UnitType> getPassengerTypesAccept();
}
