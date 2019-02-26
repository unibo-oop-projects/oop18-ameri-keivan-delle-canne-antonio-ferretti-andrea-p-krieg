package model.objects.structures;

import model.objects.AbstractGameObject;
import model.objects.Terrain;
import model.resources.Resource;

/**
 * Class that defines the standard behavior for the ResourceProducers.
 */
public class AbstractResourceProducer extends AbstractGameObject implements ResourceProducer {

    private static final int STANDARD_VALUE = 100;
    private static final int DECADING_ON_TIME = 2;
    private static final int TURNS_DURATION = 10;

    private final Resource resource;
    private final int modifier;
    private int lifeTime = 0;

    /**
     * 
     * @param resource the resource that this ResourceProducer will produce
     * 
     * @param modifier the modifier on the production
     */
    public AbstractResourceProducer(final Resource resource, final int modifier) {
        this.resource = resource;
        this.modifier = modifier;
    }

    /**
     * @param resource the resource that this ResourceProducer will produce
     */
    public AbstractResourceProducer(final Resource resource) {
        this(resource, 1);
    }

    @Override
    public boolean canBeBuilt(final Terrain terrain) {
        return !terrain.containsStructure();
    }
    
    private int produce() {
        if (super.getOwner().isPresent()) {
            return STANDARD_VALUE - (this.lifeTime++ * DECADING_ON_TIME * this.modifier);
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
        return this.resource;
    }

    @Override
    public boolean isOver() {
        return this.lifeTime == TURNS_DURATION;
    }

}
