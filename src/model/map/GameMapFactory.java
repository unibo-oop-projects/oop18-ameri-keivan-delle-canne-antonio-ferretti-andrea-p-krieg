package model.map;

import java.util.Set;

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
     * @param players the players to be inserted
     * @return a game map that has all of the passed terrain on it
     * @throws IllegalArgumentException if one of the passed structures can't be
     *                                  built in any of the passed terrains
     */
    GameMapWithCommands gameMapWithIslands(int size, Set<Player> players);
}
