package model.objects;

import java.util.Optional;

import model.player.Player;

/**
 * implements the way the object id is retrieved.
 */
public abstract class AbstractGameObject implements GameObject {
    
    Optional<Player> playerOwner = Optional.empty();

    @Override
    public Optional<Player> getPlayerOwner() {
        return this.playerOwner;
    }
    
    @Override
    public void setPlayerOwner(Player player) {
        this.playerOwner = Optional.of(player);
    }

}
