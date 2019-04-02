package model.objects.structures;

import java.util.Optional;

import model.CostImpl;
import model.player.Player;

/**
 * level 1 capital.
 */
public class Level1Capital extends CapitalImpl {

    private static final double DEFENSE_BOOST = 1.25;
    private static final int POPULATION_BOOST = 5;
    private static final String NAME = "Capital level 1";

    /**
     * Level1Capital constructor.
     * @param player that own the capital.
     */
    public Level1Capital(final Optional<Player> player) {
        super(player, NAME, DEFENSE_BOOST, POPULATION_BOOST, new CostImpl());
    }
}
