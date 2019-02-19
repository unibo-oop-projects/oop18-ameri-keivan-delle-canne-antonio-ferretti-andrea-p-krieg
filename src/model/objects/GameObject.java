package model.objects;

import java.util.Optional;

import model.player.Player;

/**
 * descrbes an objeject on the game map.
 */
public interface GameObject {

    /**
     * 
     * @return the owner of the object.
     */
    Optional<Player> getOwner();

    /**
     * sets the owner of the object as player.
     * @param player the new owner.
     */
    void setOwner(Player player);

    /**
     * removes the owner of the object.
     */
    void removeOwner();

}
