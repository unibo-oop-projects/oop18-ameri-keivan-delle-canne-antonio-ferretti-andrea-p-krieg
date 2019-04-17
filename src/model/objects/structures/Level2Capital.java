package model.objects.structures;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import model.CostImpl;
import model.player.Player;
import model.resources.Resource;
import model.resources.BasicResources;

/**
 * level 2 capital.
 */
public class Level2Capital extends CapitalImpl {

    private static final double ENEMY_ATTACK_REDUCTION = 0.60;
    private static final int POPULATION_BOOST = 10;
    private static final String NAME = "Capital level 2";
    private static final int GOLD_COST = 400;
    private static final int WOOD_COST = 400;

    /**
     * Level1Capital constructor.
     * 
     * @param player that own the capital.
     */
    public Level2Capital(final Optional<Player> player) {
        super(player, NAME, ENEMY_ATTACK_REDUCTION, POPULATION_BOOST, new CostImpl(mapOfCost()));
    }

    private static Map<Resource, Integer> mapOfCost() {
        final Map<Resource, Integer> map = new HashMap<>();
        map.put(BasicResources.GOLD, GOLD_COST);
        map.put(BasicResources.WOOD, WOOD_COST);
        return map;
    }
}
