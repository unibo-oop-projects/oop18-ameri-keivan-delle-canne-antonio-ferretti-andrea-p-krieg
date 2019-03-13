package model.objects.unit;

import java.util.HashMap;
import java.util.Map;

import model.player.Player;
import model.resources.Gold;
import model.resources.Population;
import model.resources.Resource;
import model.resources.Wood;

/**
 * level 3 unit.
 *
 */
public class Level3Unit extends UnitImpl {
    private static final UnitType TYPE = UnitType.lowDistance;
    private static final String NAME = "Army General";
    private static final int STRENGTH = 20;
    private static final int HP = 25;
    private static final int MOV_RANGE = 2;
    private static final int ATT_RANGE = 1;
    private static final int POSSIBLE_MOV = 1;
    private static final int POSSIBLE_ATT = 1;
    private static final int GOLD_COST = 200;
    private static final int WOOD_COST = 200;
    private static final int POPULATION_COST = 2;

    /**
     * class's constructor.
     * 
     * @param owner is the unit's owner.
     */
    public Level3Unit(final Player owner) {
        super(owner, NAME, STRENGTH + owner.getRace().getAttRangeBoost(TYPE),
                HP + owner.getRace().getHpBoost(TYPE),
                MOV_RANGE + owner.getRace().getMovRangeBoost(TYPE), 
                ATT_RANGE + owner.getRace().getAttRangeBoost(TYPE),
                POSSIBLE_MOV + owner.getRace().getPossibleMovBoost(TYPE),
                POSSIBLE_ATT + owner.getRace().getPossibleAttBoost(TYPE), true, mapOfCost(), new HashMap<>());
    }

    private static Map<Resource, Integer> mapOfCost() {
        final Map<Resource, Integer> map = new HashMap<>();
        map.put(new Gold(), GOLD_COST);
        map.put(new Wood(), WOOD_COST);
        map.put(new Population(), POPULATION_COST);
        return map;
    }
}
