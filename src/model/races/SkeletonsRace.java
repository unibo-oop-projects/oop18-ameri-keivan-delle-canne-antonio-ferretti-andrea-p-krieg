package model.races;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import model.objects.unit.UnitType;

/**
 * Skeletons Race.
 *
 */
public class SkeletonsRace extends RaceImpl {

//    private static final int LOW_DISTANCE_BASIC_STR = -5;
//    private static final int LOW_DISTANCE_BASIC_HP = -5;
//    private static final int LOW_DISTANCE_POSSIBLE_MOV = +1;
//    .
//    private static final int LOW_DISTANCE_STR = -15;
//    private static final int LOW_DISTANCE_HP = +15;
//    .
//    private static final int MID_DISTANCE_STR = +5;
//    private static final int MID_DISTANCE_HP = -10;
//    private static final int MID_DISTANCE_ATT_RANGE = +2;

    /**
     * Elves race constructor.
     */
    public SkeletonsRace() {
        super("Skeletons", getBoostMap());
    }

    /**
     * order: STR, HP, MOV_RANGE, ATT_RANGE, POSSIBLE_MOV, POSSIBLE_ATT.
     * 
     * @return boostMap.
     */
    private static Map<UnitType, List<Optional<Integer>>> getBoostMap() {
        final Map<UnitType, List<Optional<Integer>>> boostMap = new HashMap<>();
        boostMap.put(UnitType.lowDistanceBasic, Arrays.asList(Optional.empty(), Optional.empty(), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.empty()));
        boostMap.put(UnitType.lowDistance, Arrays.asList(Optional.empty(), Optional.empty(), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.empty()));
        boostMap.put(UnitType.midDistance, Arrays.asList(Optional.empty(), Optional.empty(), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.empty()));
        return boostMap;
    }

}
