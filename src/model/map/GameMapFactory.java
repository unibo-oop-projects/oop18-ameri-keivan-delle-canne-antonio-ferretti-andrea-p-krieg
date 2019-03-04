package model.map;

import java.util.Set;

import model.objects.structures.Structure;
import model.objects.terrains.Terrain;

/**
 * a factory of game maps.
 */
public interface GameMapFactory {

    /**
     * @param size the size of the map to generate
     * @return a game map with only the basic type of terrain of the passed size
     */
    GameMap getBasicGameMap(int size);

    /**
     * @param size       the size of the map to generate
     * @param terrains   the terrains that will compose the map
     * @param structures the structures to be put randomly on the map
     * @return a game map that has all of the passed terrain on it
     * @throws IllegalArgumentException if one of the passed structures can't be built in
     *                                  any of the passed terrains
     */
    GameMap getMapFromTerrainAndStructures(int size, Set<Terrain> terrains, Set<Structure> structures);
}
