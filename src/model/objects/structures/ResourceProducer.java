package model.objects.structures;

import java.util.Optional;

import model.resources.Resource;

/**
 * Models every Structure that can produce a specific Resource.
 */
public interface ResourceProducer extends Structure {
    /**
     * @return the quantity produced
     */
    int getQuantity();

    /**
     * @return the resource produced
     */
    Resource getResource();

    /**
     * @return whether the structure has finished to produce
     */
    boolean isOver();

    /**
     * @return the turns this structure has been producing for
     */
    Optional<Integer> getLifeTime();

}
