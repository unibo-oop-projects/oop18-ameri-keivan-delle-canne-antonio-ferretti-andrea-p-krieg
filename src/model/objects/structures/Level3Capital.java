package model.objects.structures;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import model.CostImpl;
import model.player.Player;
import model.resources.Resource;
import model.resources.BasicResources;

/**
 * level 3 capital.
 */
public class Level3Capital extends CapitalImpl {

    private static final double ENEMY_ATTACK_REDUCTION = 0.50;
    private static final int POPULATION_BOOST = 15;
    private static final String NAME = "Capital level 3";
    private static final int GOLD_COST = 1000;
    private static final int WOOD_COST = 1000;

    /**
     * Level1Capital constructor.
     * 
     * @param player that own the capital.
     */
    public Level3Capital(final Optional<Player> player) {
        super(player, NAME, ENEMY_ATTACK_REDUCTION, POPULATION_BOOST, new CostImpl(mapOfCost()));
    }

    private static Map<Resource, Integer> mapOfCost() {
        final Map<Resource, Integer> map = new HashMap<>();
        map.put(BasicResources.GOLD, GOLD_COST);
        map.put(BasicResources.WOOD, WOOD_COST);
        return map;
    }
}
