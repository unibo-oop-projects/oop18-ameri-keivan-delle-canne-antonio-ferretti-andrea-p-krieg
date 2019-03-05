package model.map;

import java.util.Map;
import java.util.Optional;

import model.map.Case;
import model.objects.structures.Structure;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import util.Coordinates;

public abstract class AbstractGameMap implements GameMap {
    protected final Map<Coordinates, Case> map;
    private final int size;

    /**
     * creates a game map of size size*size.
     * 
     * @param size the size of the map will be size*size
     */
    public AbstractGameMap(final int size) {
        this.size = size;
        this.map = generateGameMap();
    }

    /**
     * 
     * @return generates the game map
     */
    protected abstract Map<Coordinates, Case> generateGameMap();

    @Override
    public int getMapSize() {
        return this.size;
    }

    @Override

    public Optional<Unit> getUnit(Coordinates cords) {
        return this.map.get(cords).getUnit();
    }

    @Override
    public boolean canStep(Coordinates cords, Unit unit) {
        return this.map.get(cords).canStep(unit);
    }

    @Override
    public Terrain getTerrain(final Coordinates cords) {
        return this.map.get(cords).getTerrain();
    }

    @Override
    public void setStructure(final Coordinates cords, final Structure structure) {
        this.map.get(cords).setStructure(structure);
    }

    @Override
    public Optional<Structure> getStructure(final Coordinates cords) {
        return this.map.get(cords).getStructure();
    }

    @Override
    public void removeStructure(final Coordinates cords) {
        this.map.get(cords).removeStructure();
    }

    @Override

    public void setUnit(final Coordinates cords, final Unit unit) {
        this.map.get(cords).setUnit(unit);
    }

    @Override
    public void removeUnit(final Coordinates cords) {
        this.map.get(cords).removeUnit();
    }
}
