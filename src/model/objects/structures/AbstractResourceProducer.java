package model.objects.structures;

import java.util.Optional;

import model.objects.AbstractGameObject;
import model.objects.Terrain;
import model.resources.Resource;

/**
 * Class that defines the standard behavior for the ResourceProducers.
 * Implemented using Template Method pattern.
 */
public abstract class AbstractResourceProducer extends AbstractGameObject implements ResourceProducer {

    private static final int TURNS_DURATION = 10;

    private final Resource resource;
    private int lifeTime = 0;

    /**
     * @param resource the resource that this ResourceProducer will produce
     */
    public AbstractResourceProducer(final Resource resource) {
        this.resource = resource;
    }

    @Override
    public boolean canBeBuilt(final Terrain terrain) {
        return !terrain.containsStructure();
    }

    /**
     * @return the quantity produced by the ResourceProducer
     */
    public abstract int produce();

    @Override
    public Optional<Integer> getLifeTime() {
        return Optional.of(lifeTime++);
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

    /**
     * Checks whether the structure has an owner.
     */
    protected void checkOwner() {
        if (!this.getOwner().isPresent()) {
            throw new IllegalStateException("Can't produce without an owner!");
        }
    }

}
