package model.objects.unit;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import model.CostImpl;
import model.player.Player;
import model.resources.Gold;
import model.resources.Population;
import model.resources.Resource;
import model.resources.Wood;

/**
 * level one unit is a basic soldier.
 */
public class Level1Unit extends UnitImpl {

    /**
     * HUMANS: str 20 hp 25 movR 1 attR 1 posM 1 posA 1 ;
     * 
     * ORCS: str 25 hp 20 movR 1 attR 1 posM 1 posA 1 ;
     * 
     * ELVES: str 15 hp 15 movR 1 attR 1 posM 2 posA 1 ;
     * 
     * SKELETONS: str 20 hp 20 movR 1 attR 1 posM 1 posA 1 (DA MODIFICARE) .
     */
    private static final UnitType TYPE = UnitType.BasicCloseFighter;
    private static final String NAME = "Basic Soldier";
    private static final int STRENGTH = 20;
    private static final int HP = 20;
    private static final int MOV_RANGE = 4; // TODO: rimetti a 1
    private static final int ATT_RANGE = 1;
    private static final int POSSIBLE_ATT = 1;
    private static final int GOLD_COST = 100;
    private static final int WOOD_COST = 100;
    private static final int POPULATION_COST = 1;
    private static final boolean CAN_MOVE_AFTER_ATTACK = false;
    private static final boolean MOVE_ON_KILL = true;

    /**
     * class's constructor.
     * 
     * @param owner is the unit's owner.
     */
    public Level1Unit(final Player owner) {
        super(Optional.of(owner), NAME, STRENGTH + owner.getRace().getStrBoost(TYPE),
                HP + owner.getRace().getHpBoost(TYPE), MOV_RANGE + owner.getRace().getMovRangeBoost(TYPE),
                ATT_RANGE + owner.getRace().getAttRangeBoost(TYPE),
                POSSIBLE_ATT + owner.getRace().getPossibleAttBoost(TYPE), CAN_MOVE_AFTER_ATTACK, MOVE_ON_KILL,
                new CostImpl(mapOfCost()), new CostImpl());
    }

    /**
     * class's constructor. It's use to create an neutral unit.
     * A neutral unit doesn't have a creation cost and a unlock cost.
     * 
     */
    public Level1Unit() {
        super(Optional.empty(), NAME, STRENGTH, HP, MOV_RANGE, ATT_RANGE, POSSIBLE_ATT, CAN_MOVE_AFTER_ATTACK,
                MOVE_ON_KILL, new CostImpl(), new CostImpl());
    }

    private static Map<Resource, Integer> mapOfCost() {
        final Map<Resource, Integer> map = new HashMap<>();
        map.put(new Gold(), GOLD_COST);
        map.put(new Wood(), WOOD_COST);
        map.put(new Population(), POPULATION_COST);
        return map;
    }

}
