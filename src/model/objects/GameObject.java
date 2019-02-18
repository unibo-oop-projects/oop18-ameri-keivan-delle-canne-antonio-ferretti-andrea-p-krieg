package model.objects;

import java.util.Optional;

import model.player.Player;

/**
 * descrbes an objeject on the game map.
 */
public interface GameObject {

    Optional<Player> getOwner();

    void setOwner(Player player);

    void removeOwner();

}
