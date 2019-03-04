package model.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import model.CaseFactory;
import model.CaseFactoryImpl;
import model.objects.structures.Structure;
import model.objects.terrains.BasicTerrain;
import model.objects.terrains.Terrain;
import util.Coordinates;
import util.CoordinatesImpl;

/**
 * {@link GameMapFactory}.
 */
public class GameMapFactoryImpl implements GameMapFactory {

    @Override
    public GameMapWithCommands getBasicGameMap(final int size) {
        return new AbstractGameMapWithCommands(size) {

            @Override
            protected Map<Coordinates, Case> generateGameMap() {
                final Map<Coordinates, Case> result = new HashMap<>();
                final CaseFactory caseFactory = new CaseFactoryImpl();
                for (int i = 0; i < this.getMapSize(); i++) {
                    for (int j = 0; j < this.getMapSize(); j++) {
                        result.put(new CoordinatesImpl(i, j), caseFactory.getEmptyCase(new BasicTerrain()));
                    }
                }
                return result;
            }
        };
    }

    @Override
    public GameMap getMapFromTerrainAndStructures(final int size, final Set<Terrain> terrains,
            final Set<Structure> structures) {
        return new AbstractGameMap(size) {

            @Override
            protected Map<Coordinates, Case> generateGameMap() {
                // TODO Auto-generated method stub
                return null;
            }
        };
    }

}
