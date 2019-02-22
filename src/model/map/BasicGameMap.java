package model.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import model.Case;
import model.CaseFactory;
import model.CaseFactoryImpl;
import model.objects.BasicTerrain;
import model.objects.Structure;
import model.objects.Terrain;
import model.objects.unit.Unit;
import util.Coordinates;
import util.CoordinatesImpl;

//Da fare con factory, default game map, casual game map, default game map, from terrains var args, questa è default game map
//Fare classe astratta con template method per generazione mappa.
/**
 * A game map with only one type of terrain.
 */
public class BasicGameMap implements GameMap {

    private final Map<Coordinates, Case> map;
    private final int size;

    /**
     * creates a game map of size size*size.
     * 
     * @param size the size of the map will be size*size
     */
    public BasicGameMap(final int size) {
        this.size = size;
        this.map = generateGameMap();
    }

    // in futuro template method, abstract, fare map generator
    private Map<Coordinates, Case> generateGameMap() {
        final Map<Coordinates, Case> result = new HashMap<>();
        final CaseFactory caseFactory = new CaseFactoryImpl();
        for (int i = 0; i < this.size; i++) {
            for (int j = 0; j < this.size; j++) {
                result.put(new CoordinatesImpl(i, j), caseFactory.getEmptyCase(getNextTerrain()));
            }
        }
        return result;
    }

    // in futuro template method, abstract
    private Terrain getNextTerrain() {
        return new BasicTerrain();
    }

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
