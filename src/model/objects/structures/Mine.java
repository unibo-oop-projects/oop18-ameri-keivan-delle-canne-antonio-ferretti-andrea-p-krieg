package model.objects.structures;

import java.util.LinkedList;
import java.util.List;

import model.resources.Gold;

/**
 * ResourceProducer that produces Gold as a Resource.
 */
public class Mine extends AbstractResourceProducer {

    private static final int START_VALUE = 100;
    private static final int DECADING_PER_TURN = 2;

    private final List<String> correctTerrains;
    private int currentValue;

    /**
     * Initiate the Structure.
     */
    public Mine() {
        super(new Gold());
        this.correctTerrains = new LinkedList<>();
        this.correctTerrains.add("Rock");
        super.addBuildableTerrain(this.correctTerrains);
        this.currentValue = START_VALUE;
    }

    /**{@inheritDoc}**/@Override
    public int produce() {
        super.checkOwner();
        return this.currentValue - (getLifeTime() * DECADING_PER_TURN);
    }

    /**{@inheritDoc}**/@Override
    public String getDescription() {
        return "Mine\n" + super.getOwnerName();
    }

}
