package model.objects.structures;

import java.util.LinkedList;
import java.util.List;

import model.resources.BasicResources;

/**
 * ResourceProducer that produces Gold as a Resource.
 */
public class Mine extends AbstractResourceProducer {

    private static final String TERRAIN = "Base";
    private static final int INITIAL_VALUE = 5000;
    private static final int PRODUCED_VALUE = 200;

    private int total = 0;
    private int produced = 0;
    private int left = 0;
    private final List<String> correctTerrains;

    /**
     * Initiate the Structure.
     */
    public Mine() {
        super(BasicResources.GOLD);
        this.correctTerrains = new LinkedList<>();
        this.correctTerrains.add(TERRAIN);
        super.addBuildableTerrain(correctTerrains);
        total = INITIAL_VALUE;
        left = total;
    }

    /** {@inheritDoc} **/
    @Override
    public int produce(final double modifier) {
        super.checkOwner();
        produced = (int) (PRODUCED_VALUE * modifier);
        return produced;
    }

    /** {@inheritDoc} **/
    @Override
    public int getQuantity() {
        if (this.left - this.produced < 0) {
            this.produced = this.left;
            this.left = 0;
            return this.produced;
        }
        left = left - produced;
        return this.produced;
    }

    /** {@inheritDoc} **/
    @Override
    public boolean isOver() {
        return this.left == 0;
    }

    /** {@inheritDoc} **/
    @Override
    public String getDescription() {
        return "Mine\n" + super.getOwnerName() + "\nLeft: " + this.left + " / " + this.total;
    }

}
