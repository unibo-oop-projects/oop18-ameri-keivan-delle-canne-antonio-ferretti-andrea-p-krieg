package model.races;

import model.objects.unit.UnitType;

/**
 * interfaccia delle razze. ogni razza ha un nome e può: 
 * - creare le proprie particolari unità
 * - ha dei propri boost delle risorse in base a quanto è potenziato lo skill tree ( VERRA' IMPLEMENTATO QUANDO AVREMO LE RISORSE )
 */

public interface Race {

    /**
     * get the race's name.
     * 
     * @return race's name.
     */
    String getRaceName();

    /**
     * VEDI SE SERVE !!! comunque la tribù vuole nel costruttore un proprietario per
     * poi creare unità. non so se serve tornare il proprietario. ritorna il
     * giocatore che ha scelto questa tribù.
     * 
     * @return il giocatore;
     */
    // Player getPlayer();

    /**
     * ritorna il boost della forza in base alla razza.
     * 
     * @param unitType tipo di unità.
     * @return il boost.
     */
    int getStrBoost(UnitType unitType);

    /**
     * ritorna il boost della vita in base alla razza.
     * 
     * @param unitType tipo di unità.
     * @return il boost.
     */
    int getHpBoost(UnitType unitType);

    /**
     * ritorna il boost della movement range in base alla razza.
     * 
     * @param unitType tipo di unità.
     * @return il boost.
     */
    int getMovRangeBoost(UnitType unitType);

    /**
     * ritorna il boost dell'attack range in base alla razza.
     * 
     * @param unitType tipo di unità.
     * @return il boost.
     */
    int getAttRangeBoost(UnitType unitType);

    /**
     * ritorna il boost dei movimenti possibili a turno in base alla razza.
     * 
     * @param unitType tipo di unità.
     * @return il boost.
     */
    int getPossibleMovBoost(UnitType unitType);

    /**
     * ritorna il boost dei possibili attacchi a turno in base alla razza.
     * 
     * @param unitType tipo di unità.
     * @return il boost.
     */
    int getPossibleAttBoost(UnitType unitType);

}
