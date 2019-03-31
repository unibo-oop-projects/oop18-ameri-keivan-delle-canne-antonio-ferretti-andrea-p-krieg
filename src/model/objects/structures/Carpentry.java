package model.objects.structures;

import java.util.LinkedList;
import java.util.List;

import model.resources.Wood;

/**
 * Produces Wood.
 */
public class Carpentry extends AbstractResourceProducer {

    private static final String TERRAIN = "Base";
    private static final int PRODUCED_VALUE = 100;

    private int total = 0;
    private int produced = 0;
    private int left = 0;
    private final List<String> correctTerrains;

    /**
     * Initialize the Structure.
     */
    public Carpentry() {
        super(new Wood());
        this.correctTerrains = new LinkedList<>();
        this.correctTerrains.add(TERRAIN);
        super.addBuildableTerrain(correctTerrains);
        total = PRODUCED_VALUE * super.getTurnDuration();
        left = total;
    }

    /** {@inheritDoc} **/
    @Override
    public int produce() {
        super.checkOwner();
        produced = PRODUCED_VALUE;
        left = total - produced * (super.getLifeTime() + 1);
        return produced;
    }

    /** {@inheritDoc} **/
    @Override
    public String getDescription() {
        return "Carpentry\n" + super.getOwnerName() + "\nLeft: " + this.left + " / " + this.total;
    }

}
