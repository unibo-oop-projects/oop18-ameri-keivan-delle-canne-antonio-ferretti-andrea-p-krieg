package model.objects.structures;

import java.util.LinkedList;
import java.util.List;

import model.resources.Wood;

/**
 * Produces Wood.
 */
public class Carpentry extends AbstractResourceProducer {

    private static final String TERRAIN = "Base";
    private static final int START_VALUE = 100;
    private static final int DECADING_PER_TURN = 3;

    private final List<String> correctTerrains;

    /**
     * Initialize the Structure.
     */
    public Carpentry() {
        super(new Wood());
        this.correctTerrains = new LinkedList<>();
        this.correctTerrains.add(TERRAIN);
        super.addBuildableTerrain(correctTerrains);
    }

    /**{@inheritDoc}**/@Override
    public int produce() {
        super.checkOwner();
        return START_VALUE - (getLifeTime() * DECADING_PER_TURN);
    }

    /**{@inheritDoc}**/@Override
    public String getDescription() {
        return "Carpentry\n" + super.getOwnerName();
    }

}
