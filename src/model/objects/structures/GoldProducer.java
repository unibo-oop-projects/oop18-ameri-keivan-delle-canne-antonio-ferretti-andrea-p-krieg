package model.objects.structures;

import model.resources.Gold;

/**
 * ResourceProducer that produces Gold as a Resource.
 */
public class GoldProducer extends AbstractResourceProducer {

    /**
     * Initiate the Structure.
     */
    public GoldProducer() {
        super(new Gold());
    }
}
