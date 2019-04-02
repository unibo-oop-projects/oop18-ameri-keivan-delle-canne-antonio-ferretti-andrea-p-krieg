package model.objects.unit.vehicle;

import java.util.List;
import java.util.Optional;

import model.objects.unit.Unit;
import model.objects.unit.UnitType;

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
    Optional<Unit> getPassenger();

    /**
     * 
     * @return lista con i possibili tipi di passeggeri.
     */
    List<UnitType> getPassengerTypesAccept();
}
