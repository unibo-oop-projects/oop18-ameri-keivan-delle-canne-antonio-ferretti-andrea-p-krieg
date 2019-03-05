package model.objects.structures;

import java.util.LinkedList;
import java.util.List;

import model.objects.terrains.Terrain;
import model.resources.Wood;

/**
 * Produces Wood.
 */
public class WoodProducer extends AbstractResourceProducer {

    private static final int START_VALUE = 75;
    private static final int DECADING_PER_TURN = 3;

    private final List<String> correctTerrains;

    /**
     * Initialize the Structure.
     */
    public WoodProducer() {
        super(new Wood());
        this.correctTerrains = new LinkedList<>();
        this.correctTerrains.add("Forest");
        super.addBuildableTerrain(correctTerrains);
    }

    @Override
    public int produce() {
        super.checkOwner();
        return START_VALUE - (getLifeTime().get() * DECADING_PER_TURN);
    }

}
