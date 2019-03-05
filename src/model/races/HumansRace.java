package model.races;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import model.objects.unit.UnitType;

/**
 * Humans Race class.
 * 
 */
public class HumansRace extends RaceImpl {

    private static final int LOW_DISTANCE_BASIC_HP = +5;

    private static final int LOW_DISTANCE_MOV_RANGE = +2;
    private static final int LOW_DISTANCE_POSSIBLE_ATT = +1;

    private static final int MID_DISTANCE_STR = +3;

    /**
     * Humans race constructor.
     */
    public HumansRace() {
        super("Humans", getBoostMap());
    }

    private static Map<UnitType, List<Optional<Integer>>> getBoostMap() {
        final Map<UnitType, List<Optional<Integer>>> boostMap = new HashMap<>();
        boostMap.put(UnitType.lowDistanceBasic, Arrays.asList(Optional.empty(), Optional.of(LOW_DISTANCE_BASIC_HP),
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
        boostMap.put(UnitType.lowDistance,
                Arrays.asList(Optional.empty(), Optional.empty(), Optional.of(LOW_DISTANCE_MOV_RANGE), Optional.empty(),
                        Optional.empty(), Optional.of(LOW_DISTANCE_POSSIBLE_ATT)));
        boostMap.put(UnitType.midDistance, Arrays.asList(Optional.of(MID_DISTANCE_STR), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
        return boostMap;
    }

}
