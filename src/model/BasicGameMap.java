package model;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import model.objects.BasicPg;
import model.objects.BasicTerrain;
import model.objects.Pg;
import model.objects.Structure;
import model.objects.Terrain;
import util.Coordinates;
import util.CoordinatesImpl;

//da fare con factory, default game map, casual game map, default game map, from terrains var args, questa è default game map
/**
 * a game map with only one type of terrain. fare classe astratta con template
 * method per generazione mappa.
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
    public Optional<Pg> getPg(Coordinates cords) {
        return this.map.get(cords).getPg();
    }

    @Override
    public boolean canStep(Coordinates cords, Pg pg) {
        return this.map.get(cords).canStep(pg);
    }

    @Override
    public Terrain getTerrain(Coordinates cords) {
        return this.map.get(cords).getTerrain();
    }

    @Override
    public void setStructure(Coordinates cords, Structure structure) {
        this.map.get(cords).setStructure(structure);
    }

    @Override
    public Optional<Structure> getStructure(Coordinates cords) {
        return this.map.get(cords).getStructure();
    }

    @Override
    public void removeStructure(Coordinates cords) {
        this.map.get(cords).removeStructure();
    }

    @Override
    public void onStep(Coordinates cords, Pg pg) {
        this.map.get(cords).onStep(pg);
    }

    @Override
    public void setPg(Coordinates cords, Pg pg) {
        this.map.get(cords).setPg(pg);
    }

    @Override
    public void removePg(Coordinates cords) {
        this.map.get(cords).removePg();
    }

}
