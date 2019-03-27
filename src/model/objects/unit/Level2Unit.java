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
 * level two unit is an mid distance soldier, like archer.
 */
public class Level2Unit extends UnitImpl {

    private static final UnitType TYPE = UnitType.BasicDistanceFighter;
    private static final String NAME = "Basic Distance Soldier";
    private static final int STRENGTH = 10;
    private static final int HP = 15;
    private static final int MOV_RANGE = 1;
    private static final int ATT_RANGE = 2;
    private static final int POSSIBLE_ATT = 1;
    private static final int GOLD_COST = 50;
    private static final int WOOD_COST = 150;
    private static final int POPULATION_COST = 1;
    private static final boolean CAN_MOVE_AFTER_ATTACK = false;
    private static final boolean MOVE_ON_KILL = false;

    /**
     * class's constructor.
     * 
     * @param owner is the unit's owner.
     */
    public Level2Unit(final Player owner) {
        super(owner, NAME, STRENGTH + owner.getRace().getStrBoost(TYPE), HP + owner.getRace().getHpBoost(TYPE),
                MOV_RANGE + owner.getRace().getMovRangeBoost(TYPE), ATT_RANGE + owner.getRace().getAttRangeBoost(TYPE),
                POSSIBLE_ATT + owner.getRace().getPossibleAttBoost(TYPE), CAN_MOVE_AFTER_ATTACK, MOVE_ON_KILL,
                Optional.of(mapOfCost()), Optional.empty());
    }

    private static Map<Resource, Integer> mapOfCost() {
        final Map<Resource, Integer> map = new HashMap<>();
        map.put(new Gold(), GOLD_COST);
        map.put(new Wood(), WOOD_COST);
        map.put(new Population(), POPULATION_COST);
        return map;
    }

}
