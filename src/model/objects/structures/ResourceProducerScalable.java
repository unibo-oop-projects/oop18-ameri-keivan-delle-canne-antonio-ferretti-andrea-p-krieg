package model.objects.structures;

import java.util.Optional;

/**
 * Models every Structure that can produce a specific Resource and has a life duration.
 */
public interface ResourceProducerScalable extends ResourceProducer {

    /**
     * @return whether the structure has finished to produce
     */
    boolean isOver();

    /**
     * @return the turns this structure has been producing for
     */
    Optional<Integer> getLifeTime();
}
