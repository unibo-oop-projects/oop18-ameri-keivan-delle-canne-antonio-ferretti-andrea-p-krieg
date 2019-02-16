package model.objects;

import java.util.Optional;

import model.player.Player;

/**
 * descrive un oggetto del model.
 */
public interface GameObject {

    Optional<Player> getPlayerOwner();

    void setPlayerOwner(Player player);

}
