package model.objects.structures;

import model.resources.Wood;

/**
 * Produces Wood.
 */
public class WoodProducer extends AbstractResourceProducer {

    private static final int START_VALUE = 75;
    private static final int DECADING_PER_TURN = 3;
    
    /**
     * Initialize the Structure.
     */
    public WoodProducer() {
        super(new Wood());
    }

    @Override
    public int produce() {
        super.checkOwner();
        return START_VALUE - (getLifeTime().get() * DECADING_PER_TURN);
    }
}
