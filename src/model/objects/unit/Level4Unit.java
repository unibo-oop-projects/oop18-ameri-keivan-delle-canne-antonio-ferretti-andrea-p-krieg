package model.objects.unit;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import model.player.Player;
import model.resources.Gold;
import model.resources.Population;
import model.resources.Resource;
import model.resources.Wood;

/**
 * level 4 unit.
 *
 */
public class Level4Unit extends UnitImpl {

    private static final UnitType TYPE = UnitType.DistanceFighter;
    private static final String NAME = "Breakout Unit";
    private static final int STRENGTH = 10;
    private static final int HP = 20;
    private static final int MOV_RANGE = 1;
    private static final int ATT_RANGE = 5;
    private static final int POSSIBLE_MOV = 1;
    private static final int POSSIBLE_ATT = 1;
    private static final int GOLD_COST = 400;
    private static final int WOOD_COST = 400;
    private static final int POPULATION_COST = 3;

    /**
     * class's constructor.
     * 
     * @param owner is the unit's owner.
     */
    public Level4Unit(final Player owner) {
        super(owner, NAME, STRENGTH + owner.getRace().getAttRangeBoost(TYPE), HP + owner.getRace().getHpBoost(TYPE),
                MOV_RANGE + owner.getRace().getMovRangeBoost(TYPE), ATT_RANGE + owner.getRace().getAttRangeBoost(TYPE),
                POSSIBLE_MOV + owner.getRace().getPossibleMovBoost(TYPE),
                POSSIBLE_ATT + owner.getRace().getPossibleAttBoost(TYPE), true, Optional.of(mapOfCost()),
                Optional.empty());
    }

    private static Map<Resource, Integer> mapOfCost() {
        final Map<Resource, Integer> map = new HashMap<>();
        map.put(new Gold(), GOLD_COST);
        map.put(new Wood(), WOOD_COST);
        map.put(new Population(), POPULATION_COST);
        return map;
    }
}
