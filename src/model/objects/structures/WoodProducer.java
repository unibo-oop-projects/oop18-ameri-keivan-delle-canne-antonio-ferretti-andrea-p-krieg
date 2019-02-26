package model.objects.structures;

import model.resources.Wood;

/**
 * Produces Wood.
 */
public class WoodProducer extends AbstractResourceProducer {

    /**
     * Initialize the Structure.
     */
    public WoodProducer() {
        super(new Wood());
    }
}
