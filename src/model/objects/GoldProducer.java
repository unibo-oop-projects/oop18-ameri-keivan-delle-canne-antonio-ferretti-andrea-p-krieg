package model.objects;

import java.util.Optional;

import model.player.Player;
import model.resources.Gold;
import model.resources.Resource;

/**
 * The structure that produces the gold resource.
 */
public class GoldProducer implements ResourceProducer {

    private static final int STANDARD_VALUE = 100;
    private static final int DECADING_ON_TIME = 2;
    private static final int TURNS_DURATION = 10;
    private static final Resource RESOURCE = new Gold();
    
    private int lifeTime = 0;
    private Optional<Player> owner = Optional.empty();
    
    @Override
    public boolean canBeBuilt(final Terrain terrain) {
        return !terrain.containsStructure();
    }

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
    public boolean isOver() {
        return this.lifeTime == TURNS_DURATION;
    }
    
    private int produce() {
        if(this.owner.isPresent()) {
            return STANDARD_VALUE - (this.lifeTime++ * DECADING_ON_TIME);
        } else {
            throw new IllegalStateException("Can't produce without an owner!");
        }
    }

    @Override
    public int getQuantity() {
        return this.produce();
    }

    @Override
    public Resource getResource() {
        return RESOURCE;
    }

}
