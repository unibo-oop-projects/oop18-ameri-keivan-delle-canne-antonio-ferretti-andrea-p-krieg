package model.objects.structures;

import java.util.Optional;

import model.objects.AbstractGameObject;
import model.objects.Terrain;
import model.player.Player;
import model.resources.Gold;
import model.resources.Resource;

/**
 * The structure that produces the gold resource.
 */
public class GoldProducer extends AbstractGameObject implements ResourceProducer {

    private static final int STANDARD_VALUE = 100;
    private static final int DECADING_ON_TIME = 2;
    private static final int TURNS_DURATION = 10;
    private static final Resource RESOURCE = new Gold();
    
    private int lifeTime = 0;
    
    @Override
    public boolean canBeBuilt(final Terrain terrain) {
        return !terrain.containsStructure();
    }

    @Override
    public boolean isOver() {
        return this.lifeTime == TURNS_DURATION;
    }
    
    private int produce() {
        if(super.getOwner().isPresent()) {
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
