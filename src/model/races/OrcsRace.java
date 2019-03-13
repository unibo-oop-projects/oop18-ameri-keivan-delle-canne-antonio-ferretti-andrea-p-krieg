package model.races;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import model.objects.unit.UnitType;

/**
 * Orcs race.
 * 
 */
public class OrcsRace extends RaceImpl {

    private static final int LOW_DISTANCE_BASIC_STR = +5;

    private static final int LOW_DISTANCE_STR = +10;
    private static final int LOW_DISTANCE_HP = -5;

    private static final int MID_DISTANCE_STR = -2;
    private static final int MID_DISTANCE_HP = -3;
    private static final int MID_DISTANCE_MOV_RANGE = +1;
    private static final int MID_DISTANCE_ATT_RANGE = +1;

    /**
     * Orcs race constructor.
     */
    public OrcsRace() {
        super("Orcs", getBoostMap());
    }

    // TODO: VEDERE SE FARE LA CLASSE ASTRATTA CON QUESTO METODO: PER ORA MI DAVA PROBLEMI.
    // NEL COSTRUTTORE.
    private static Map<UnitType, List<Optional<Integer>>> getBoostMap() {
        final Map<UnitType, List<Optional<Integer>>> boostMap = new HashMap<>();
        boostMap.put(UnitType.lowDistanceBasic, Arrays.asList(Optional.of(LOW_DISTANCE_BASIC_STR), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
        boostMap.put(UnitType.lowDistance, Arrays.asList(Optional.of(LOW_DISTANCE_STR), Optional.of(LOW_DISTANCE_HP),
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
        boostMap.put(UnitType.midDistance,
                Arrays.asList(Optional.of(MID_DISTANCE_STR), Optional.of(MID_DISTANCE_HP),
                        Optional.of(MID_DISTANCE_MOV_RANGE), Optional.of(MID_DISTANCE_ATT_RANGE), Optional.empty(),
                        Optional.empty()));
        return boostMap;
    }
}
