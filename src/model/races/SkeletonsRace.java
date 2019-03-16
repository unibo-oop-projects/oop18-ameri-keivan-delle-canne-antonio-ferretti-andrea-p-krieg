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
    private static final int BASIC_CLOSE_FIGHTER_STR = -5;
    private static final int BASIC_CLOSE_FIGHTER_HP = +10;

    private static final int BASIC_DISTANCE_FIGHTER_STR = +5;
    private static final int BASIC_DISTANCE_FIGHTER_HP = -10;
    private static final int BASIC_DISTANCE_FIGHTER_ATT_RANGE = +1;

    private static final int CLOSE_FIGHTER_STR = -15;
    private static final int CLOSE_FIGHTER_HP = +15;
    private static final int CLOSE_FIGHTER_POSSIBLE_ATT = +1;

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
        boostMap.put(UnitType.BasicCloseFighter,
                Arrays.asList(Optional.of(BASIC_CLOSE_FIGHTER_STR), Optional.of(BASIC_CLOSE_FIGHTER_HP),
                        Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
        boostMap.put(UnitType.BasicDistanceFighter,
                Arrays.asList(Optional.of(BASIC_DISTANCE_FIGHTER_STR), Optional.of(BASIC_DISTANCE_FIGHTER_HP),
                        Optional.empty(), Optional.of(BASIC_DISTANCE_FIGHTER_ATT_RANGE), Optional.empty(),
                        Optional.empty()));
        boostMap.put(UnitType.CloseFighter, Arrays.asList(Optional.of(CLOSE_FIGHTER_STR), Optional.of(CLOSE_FIGHTER_HP),
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.of(CLOSE_FIGHTER_POSSIBLE_ATT)));
        boostMap.put(UnitType.DistanceFighter, Arrays.asList(Optional.empty(), Optional.empty(), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.empty()));
        boostMap.put(UnitType.CloseHero, Arrays.asList(Optional.empty(), Optional.empty(), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.empty()));
        boostMap.put(UnitType.DistanceHero, Arrays.asList(Optional.empty(), Optional.empty(), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.empty()));
        return boostMap;
    }

}
