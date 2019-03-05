package model.objects.structures;

import model.resources.Gold;

/**
 * ResourceProducer that produces Gold as a Resource.
 */
public class GoldProducer extends AbstractResourceProducer {

    private static final int START_VALUE = 100;
    private static final int DECADING_PER_TURN = 2;

    /**
     * Initiate the Structure.
     */
    public GoldProducer() {
        super(new Gold());
    }

    @Override
    public int produce() {
        super.checkOwner();
        return START_VALUE - (getLifeTime().get() * DECADING_PER_TURN);
    }
}
