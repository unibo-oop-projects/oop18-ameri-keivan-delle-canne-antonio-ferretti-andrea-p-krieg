package model.map;

import java.util.Map;
import java.util.Set;

import model.objects.structures.Structure;
import model.objects.terrains.Terrain;
import model.player.Player;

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
	 * @param size the size of the map to generate
	 * @return a game map that has all of the passed terrain on it
	 * @throws IllegalArgumentException if one of the passed structures can't be
	 *                                  built in any of the passed terrains
	 */
	public GameMapWithCommands GameMapWithIslands(final int size, final Set<Player> players);

	/**
	 * @param size                the size of the map to generate
	 * @param terrainOrganization the terrains that will compose the map associated
	 *                            with the structures that will be built on those
	 * @return a game map that has all of the passed terrain on it
	 * @throws IllegalArgumentException if one of the passed structures can't be
	 *                                  built in any of the passed terrains
	 */
	GameMapWithCommands getMapFromTerrainAndStructures(int size, final Set<Player> players,
			final Map<Terrain, Map<Structure, Integer>> terrainOrganization);
}
