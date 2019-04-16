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
 * Skeletons Race.
 *
 */
public class SkeletonsRace extends RaceImpl {

    private static final int BASIC_CLOSE_FIGHTER_STR = -5;
    private static final int BASIC_CLOSE_FIGHTER_HP = -10;
    private static final int BASIC_CLOSE_FIGHTER_GOLD = -40;
    private static final int BASIC_CLOSE_FIGHTER_WOOD = -50;

    private static final int BASIC_DISTANCE_FIGHTER_STR = +3;
    private static final int BASIC_DISTANCE_FIGHTER_HP = -9;
    private static final int BASIC_DISTANCE_FIGHTER_GOLD = -10;
    private static final int BASIC_DISTANCE_FIGHTER_WOOD = -10;

    private static final int CLOSE_FIGHTER_STR = -5;
    private static final int CLOSE_FIGHTER_HP = -10;
    private static final int CLOSE_FIGHTER_GOLD = -40;
    private static final int CLOSE_FIGHTER_WOOD = -40;
    private static final int CLOSE_FIGHTER_POP = -1;

    private static final int DISTANCE_FIGHTER_STR = +10;
    private static final int DISTANCE_FIGHTER_GOLD = +50;

    private static final int CLOSE_HERO_STR = -15;
    private static final int CLOSE_HERO_HP = -5;
    private static final int CLOSE_HERO_POSS_ATT = 2;
    private static final int CLOSE_HERO_GOLD = -30;
    private static final int CLOSE_HERO_WOOD = -30;

    private static final int DISTANCE_HERO_STR = +10;
    private static final int DISTANCE_HERO_HP = -8;
    private static final int DISTANCE_HERO_MOV_RANGE = +1;
    private static final int DISTANCE_HERO_GOLD = -30;
    private static final int DISTANCE_HERO_WOOD = -20;

    /**
     * Skeletons race constructor.
     */
    public SkeletonsRace() {
        super("Skeletons", getBoostMap(), getBoostCostMap());
    }

    /**
     * order: STR, HP, MOV_RANGE, ATT_RANGE, POSSIBLE_ATT.
     * 
     * @return boostMap.
     */
    private static Map<UnitType, List<Optional<Integer>>> getBoostMap() {
        final Map<UnitType, List<Optional<Integer>>> boostMap = new HashMap<>();
        boostMap.put(UnitType.BasicCloseFighter, Arrays.asList(Optional.of(BASIC_CLOSE_FIGHTER_STR),
                Optional.of(BASIC_CLOSE_FIGHTER_HP), Optional.empty(), Optional.empty(), Optional.empty()));
        boostMap.put(UnitType.BasicDistanceFighter, Arrays.asList(Optional.of(BASIC_DISTANCE_FIGHTER_STR),
                Optional.of(BASIC_DISTANCE_FIGHTER_HP), Optional.empty(), Optional.empty(), Optional.empty()));
        boostMap.put(UnitType.CloseFighter, Arrays.asList(Optional.of(CLOSE_FIGHTER_STR), Optional.of(CLOSE_FIGHTER_HP),
                Optional.empty(), Optional.empty(), Optional.empty()));
        boostMap.put(UnitType.DistanceFighter, Arrays.asList(Optional.of(DISTANCE_FIGHTER_STR), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.empty()));
        boostMap.put(UnitType.CloseHero, Arrays.asList(Optional.of(CLOSE_HERO_STR), Optional.of(CLOSE_HERO_HP),
                Optional.empty(), Optional.empty(), Optional.of(CLOSE_HERO_POSS_ATT)));
        boostMap.put(UnitType.DistanceHero, Arrays.asList(Optional.of(DISTANCE_HERO_STR), Optional.of(DISTANCE_HERO_HP),
                Optional.of(DISTANCE_HERO_MOV_RANGE), Optional.empty(), Optional.empty()));
        return boostMap;
    }

    private static Map<UnitType, Cost> getBoostCostMap() {
        final Map<UnitType, Cost> costMap = new HashMap<>();
        final Map<Resource, Integer> cost = new HashMap<>();
        cost.put(BasicResources.GOLD, BASIC_CLOSE_FIGHTER_GOLD);
        cost.put(BasicResources.WOOD, BASIC_CLOSE_FIGHTER_WOOD);
        costMap.put(UnitType.BasicCloseFighter, new CostImpl(new HashMap<>(cost)));
        cost.clear();
        cost.put(BasicResources.GOLD, BASIC_DISTANCE_FIGHTER_GOLD);
        cost.put(BasicResources.WOOD, BASIC_DISTANCE_FIGHTER_WOOD);
        costMap.put(UnitType.BasicDistanceFighter, new CostImpl(new HashMap<>(cost)));
        cost.clear();
        cost.put(BasicResources.GOLD, CLOSE_FIGHTER_GOLD);
        cost.put(BasicResources.WOOD, CLOSE_FIGHTER_WOOD);
        cost.put(BasicResources.POPULATION, CLOSE_FIGHTER_POP);
        costMap.put(UnitType.CloseFighter, new CostImpl(new HashMap<>(cost)));
        cost.clear();
        cost.put(BasicResources.GOLD, DISTANCE_FIGHTER_GOLD);
        costMap.put(UnitType.DistanceFighter, new CostImpl(new HashMap<>(cost)));
        cost.clear();
        cost.put(BasicResources.GOLD, CLOSE_HERO_GOLD);
        cost.put(BasicResources.WOOD, CLOSE_HERO_WOOD);
        costMap.put(UnitType.CloseHero, new CostImpl(new HashMap<>(cost)));
        cost.clear();
        cost.put(BasicResources.GOLD, DISTANCE_HERO_GOLD);
        cost.put(BasicResources.WOOD, DISTANCE_HERO_WOOD);
        costMap.put(UnitType.DistanceHero, new CostImpl(new HashMap<>(cost)));
        cost.clear();
        return costMap;
    }

}
