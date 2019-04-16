package model.races;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import model.Cost;
import model.CostImpl;
import model.objects.unit.UnitType;
import model.resources.BasicResources;
import model.resources.Resource;

/**
 * Humans Race class.
 * 
 */
public class HumansRace extends RaceImpl {

    private static final int BASIC_CLOSE_FIGHTER_HP = +5;
    private static final int BASIC_CLOSE_FIGHTER_WOOD = +10;

    private static final int BASIC_DISTANCE_FIGHTER_STR = +2;

    private static final int CLOSE_FIGHTER_STR = +5;
    private static final int CLOSE_FIGHTER_POSSIBLE_ATT = -1;

    private static final int DISTANCE_FIGHTER_HP = +10;

    private static final int CLOSE_HERO_HP = +20;
    private static final int CLOSE_HERO_GOLD = +50;

    private static final int DISTANCE_HERO_MOV_RANGE = +1;
    private static final int DISTANCE_HERO_ATT_RANGE = -2;
    private static final int DISTANCE_HERO_POSS_ATT = +1;

    /**
     * Elves race constructor.
     */
    public HumansRace() {
        super("Humans", getBoostMap(), getBoostCostMap());
    }

    /**
     * order: STR, HP, MOV_RANGE, ATT_RANGE, POSSIBLE_ATT.
     * 
     * @return boostMap.
     */
    private static Map<UnitType, List<Optional<Integer>>> getBoostMap() {
        final Map<UnitType, List<Optional<Integer>>> boostMap = new HashMap<>();
        boostMap.put(UnitType.BasicCloseFighter, Arrays.asList(Optional.empty(), Optional.of(BASIC_CLOSE_FIGHTER_HP),
                Optional.empty(), Optional.empty(), Optional.empty()));
        boostMap.put(UnitType.BasicDistanceFighter, Arrays.asList(Optional.of(BASIC_DISTANCE_FIGHTER_STR),
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
        boostMap.put(UnitType.CloseFighter, Arrays.asList(Optional.of(CLOSE_FIGHTER_STR), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.of(CLOSE_FIGHTER_POSSIBLE_ATT)));
        boostMap.put(UnitType.DistanceFighter, Arrays.asList(Optional.empty(), Optional.of(DISTANCE_FIGHTER_HP),
                Optional.empty(), Optional.empty(), Optional.empty()));
        boostMap.put(UnitType.CloseHero, Arrays.asList(Optional.empty(), Optional.of(CLOSE_HERO_HP), Optional.empty(),
                Optional.empty(), Optional.empty()));
        boostMap.put(UnitType.DistanceHero, Arrays.asList(Optional.empty(), Optional.empty(), Optional.of(DISTANCE_HERO_MOV_RANGE),
                Optional.of(DISTANCE_HERO_ATT_RANGE), Optional.of(DISTANCE_HERO_POSS_ATT)));
        return boostMap;
    }

    private static Map<UnitType, Cost> getBoostCostMap() {
        final Map<UnitType, Cost> costMap = new HashMap<>();
        final Map<Resource, Integer> cost = new HashMap<>();
        cost.put(BasicResources.WOOD, BASIC_CLOSE_FIGHTER_WOOD);
        costMap.put(UnitType.BasicCloseFighter, new CostImpl(new HashMap<>(cost)));
        cost.clear();
        costMap.put(UnitType.BasicDistanceFighter, new CostImpl());
        costMap.put(UnitType.CloseFighter, new CostImpl());
        costMap.put(UnitType.DistanceFighter, new CostImpl());
        cost.put(BasicResources.GOLD, CLOSE_HERO_GOLD);
        costMap.put(UnitType.CloseHero, new CostImpl(new HashMap<>(cost)));
        cost.clear();
        costMap.put(UnitType.DistanceHero, new CostImpl());
        return costMap;
    }

}
