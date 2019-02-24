package model.objects;

import java.util.Optional;

import model.player.Player;

/**
<<<<<<< HEAD
 * Describes an object on the game map.
=======
 * describes an objeject on the game map.
 * create class ownable game object, since terrain doesn't have owner.
>>>>>>> 82fbf3c9f66dab54a92ee21fe38b6d4051d24040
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
