package model.objects.structures;

import java.util.LinkedList;
import java.util.List;

import model.resources.Gold;

/**
 * ResourceProducer that produces Gold as a Resource.
 */
public class Mine extends AbstractResourceProducer {

    private static final String TERRAIN = "Rock";
    private static final int PRODUCED_VALUE = 100;

    private int total = 0;
    private int produced = 0;
    private int left = 0;
    private final List<String> correctTerrains;

    /**
     * Initiate the Structure.
     */
    public Mine() {
        super(new Gold());
        this.correctTerrains = new LinkedList<>();
        this.correctTerrains.add(TERRAIN);
        super.addBuildableTerrain(this.correctTerrains);
        total = PRODUCED_VALUE * super.getTurnDuration();
        left = total;
    }

    /**{@inheritDoc}**/@Override
    public int produce() {
        super.checkOwner();
        produced = PRODUCED_VALUE;
        left = total - produced * (super.getLifeTime() + 1);
        return produced;
    }

    /**{@inheritDoc}**/@Override
    public String getDescription() {
        return "Mine\n" + super.getOwnerName() + "\nLeft: " + this.left + " / " + this.total;
    }

}
