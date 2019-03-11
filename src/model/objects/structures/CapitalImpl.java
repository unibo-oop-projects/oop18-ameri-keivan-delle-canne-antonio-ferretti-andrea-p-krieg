package model.objects.structures;

import java.util.Optional;

import model.player.Player;

/**
 * IMPLEMENTAZIONE DELLA CAPITALE.
 *
 */
public class CapitalImpl extends CityImpl implements Capital {

    /**
     * costruttore.
     * 
     * @param player .
     */
    public CapitalImpl(final Optional<Player> player) {
        super(player);
    }

    @Override
    public int getDefenseBoost() {
        // TODO Auto-generated method stub
        return 0;
    }

}
