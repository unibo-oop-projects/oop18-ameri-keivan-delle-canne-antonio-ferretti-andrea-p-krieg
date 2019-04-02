package model.map;

import java.util.Map;
import java.util.Optional;

import model.map.Case;
import model.objects.structures.OwnableStructure;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import util.Coordinates;

public abstract class AbstractGameMap implements GameMap {
    private final Map<Coordinates, Case> map;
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

    /**{@inheritDoc}**/@Override
    public int getMapSize() {
        return this.size;
    }

    /**{@inheritDoc}**/@Override

    public Optional<Unit> getUnit(Coordinates cords) {
        return this.map.get(cords).getUnit();
    }

    /**{@inheritDoc}**/@Override
    public boolean canStep(Coordinates cords, Unit unit) {
        return this.map.get(cords).canStep(unit);
    }

    /**{@inheritDoc}**/@Override
    public Terrain getTerrain(final Coordinates cords) {
        return this.map.get(cords).getTerrain();
    }

    /**{@inheritDoc}**/@Override
    public void setStructure(final Coordinates cords, final OwnableStructure structure) {
        this.map.get(cords).setStructure(structure);
    }

    /**{@inheritDoc}**/@Override
    public Optional<OwnableStructure> getStructure(final Coordinates cords) {
        return this.map.get(cords).getStructure();
    }

    /**{@inheritDoc}**/@Override
    public void removeStructure(final Coordinates cords) {
        this.map.get(cords).removeStructure();
    }

    /**{@inheritDoc}**/@Override

    public void setUnit(final Coordinates cords, final Unit unit) {
        this.map.get(cords).setUnit(unit);
    }

    /**{@inheritDoc}**/@Override
    public void removeUnit(final Coordinates cords) {
        this.map.get(cords).removeUnit();
    }
}
