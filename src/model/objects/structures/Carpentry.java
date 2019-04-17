package model.objects.structures;

import java.util.LinkedList;
import java.util.List;

import model.resources.BasicResources;

/**
 * Produces Wood.
 */
public class Carpentry extends AbstractResourceProducer {

    private static final String TERRAIN = "Base";
    private static final int INITIAL_VALUE = 5000;
    private static final int PRODUCED_VALUE = 200;

    private int total = 0;
    private int produced = 0;
    private int left = 0;
    private final List<String> correctTerrains;

    /**
     * Initialize the Structure.
     */
    public Carpentry() {
        super(BasicResources.WOOD);
        this.correctTerrains = new LinkedList<>();
        this.correctTerrains.add(TERRAIN);
        super.addBuildableTerrain(correctTerrains);
        this.total = INITIAL_VALUE;
        this.left = this.total;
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
        this.left -= this.produced;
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
        return "Carpentry\n" + super.getOwnerName() + "\nLeft: " + this.left + " / " + this.total;
    }

}
