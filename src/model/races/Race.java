package model.races;

import model.Cost;
import model.objects.unit.UnitType;

/**
 *  The Race interface represent a race.
 */

public interface Race {

    /**
     * get the race's name.
     * 
     * @return race's name.
     */
    String getRaceName();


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
     * ritorna il boost dei possibili attacchi a turno in base alla razza.
     * 
     * @param unitType tipo di unità.
     * @return il boost.
     */
    int getPossibleAttBoost(UnitType unitType);
    
    /**
     * 
     * @param unitType
     * @return
     */
    Cost getCost(UnitType unitType);

}
