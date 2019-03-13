package model.objects;

import java.util.Optional;

import model.player.Player;

/**
 * implements the way the object id is retrieved.
 */
public abstract class AbstractGameObject implements GameObject {

    private static final String NEUTRAL = "Neutral";
    private Optional<Player> owner = Optional.empty();

    @Override
    public Optional<Player> getOwner() {
        return this.owner;
    }

    @Override
    public void setOwner(final Player player) {
        this.owner = Optional.of(player);
    }

    @Override
    public void removeOwner() {
        this.owner = Optional.empty();
    }

    @Override
    public boolean hasComplexDescription() {
        return false;
    }
    
    @Override
    public String getOwnerName() {
        return this.owner.isPresent() ? owner.get().getName() : NEUTRAL;
    }

}
