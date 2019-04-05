package model.objects.unit;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import model.Cost;
import model.CostImpl;
import model.player.Player;
import model.resources.Gold;
import model.resources.Population;
import model.resources.Resource;
import model.resources.Wood;

/**
 * level 6 unit. NON POTRO' AVERE PIU' DI UN EROE NELLA PARTITA
 *
 */
public class Level6Unit extends UnitImpl {

    private static final UnitType TYPE = UnitType.CloseHero;
    private static final String NAME = "General"; // poi potrei mettere nomi casuali per gli eroi
    private static final int STRENGTH = 30;
    private static final int HP = 25;
    private static final int MOV_RANGE = 2;
    private static final int ATT_RANGE = 1;
    private static final int POSSIBLE_ATT = 1;
    private static final int GOLD_COST = 550;
    private static final int WOOD_COST = 550;
    private static final int POPULATION_COST = 4;
    private static final int UNLOCK_GOLD_COST = 800;
    private static final int UNLOCK_WOOD_COST = 800;
    private static final boolean CAN_MOVE_AFTER_ATTACK = false;
    private static final boolean MOVE_ON_KILL = true;

    /**
     * class's constructor.
     * 
     * @param owner is the unit's owner.
     */
    public Level6Unit(final Player owner) {
        super(Optional.of(owner), NAME, STRENGTH + owner.getRace().getStrBoost(TYPE),
                HP + owner.getRace().getHpBoost(TYPE), MOV_RANGE + owner.getRace().getMovRangeBoost(TYPE),
                ATT_RANGE + owner.getRace().getAttRangeBoost(TYPE),
                POSSIBLE_ATT + owner.getRace().getPossibleAttBoost(TYPE), CAN_MOVE_AFTER_ATTACK, MOVE_ON_KILL,
                new CostImpl(mapOfCost(owner.getRace().getCost(TYPE))), new CostImpl(mapOfUnlockCost()));
    }

    /**
     * class's constructor. It's use to create an neutral unit. A neutral unit
     * doesn't have a creation cost and a unlock cost.
     * 
     */
    public Level6Unit() {
        super(Optional.empty(), NAME, STRENGTH, HP, MOV_RANGE, ATT_RANGE, POSSIBLE_ATT, CAN_MOVE_AFTER_ATTACK,
                MOVE_ON_KILL, new CostImpl(), new CostImpl(mapOfUnlockCost()));
    }

    private static Map<Resource, Integer> mapOfCost(final Cost cost) {
        final Map<Resource, Integer> map = new HashMap<>();
        map.put(new Gold(), GOLD_COST);
        map.put(new Wood(), WOOD_COST);
        map.put(new Population(), POPULATION_COST);
        if(cost.getCost().isPresent()) {
            cost.getCost().get().entrySet().stream().forEach(e -> {
                if(map.containsKey(e.getKey())) {
                    map.put(e.getKey(), map.get(e.getKey()) + e.getValue());
                } else {
                    map.put(e.getKey(), e.getValue());
                }
            });
        }
        return map;
    }

    private static Map<Resource, Integer> mapOfUnlockCost() {
        final Map<Resource, Integer> map = new HashMap<>();
        map.put(new Gold(), UNLOCK_GOLD_COST);
        map.put(new Wood(), UNLOCK_WOOD_COST);
        return map;
    }

}
