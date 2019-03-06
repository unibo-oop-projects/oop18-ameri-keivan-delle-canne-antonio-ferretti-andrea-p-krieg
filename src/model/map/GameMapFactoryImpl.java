package model.map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import model.CaseFactory;
import model.CaseFactoryImpl;
import model.objects.structures.City;
import model.objects.structures.CityImpl;
import model.objects.structures.Structure;
import model.objects.terrains.BasicTerrain;
import model.objects.terrains.Terrain;
import model.objects.terrains.WaterTerrain;
import model.player.Player;
import util.Coordinates;
import util.Rectangle;
import util.RectangleFactory;
import util.RectangleFactoryImpl;
import util.RectangleImpl;

/**
 * {@link GameMapFactory}.
 */
public class GameMapFactoryImpl implements GameMapFactory {

    @Override
    public GameMapWithCommands getBasicGameMap(final int size) {
        return new AbstractGameMapWithCommands(size) {

            @Override
            protected Map<Coordinates, Case> generateGameMap() {
                return new RectangleImpl<Case>(size, size, () -> new CaseImpl(new BasicTerrain())).toMap();
            }
        };
    }

    @Override
    public GameMap getMapFromTerrainAndStructures(final int size, final Set<Player> players,
            final Map<Terrain, Set<Structure>> terrainOrganization) {
        return new AbstractGameMap(size) {

            @Override
            protected Map<Coordinates, Case> generateGameMap() {
                final Map<Coordinates, Case> result = new HashMap<>();
                final CaseFactory caseFactory = new CaseFactoryImpl();
                final int playerSpaceSize = size / 2;
                final RectangleFactory<Terrain> terrainFactory = new RectangleFactoryImpl<>();

                // creating a capital for each player
                final List<City> capitals = players.stream().map(p -> new CityImpl(Optional.of(p))).collect(Collectors.toList());
                // generating the map terrain
                // generating the islands, those will be sourrounded with one layer of water and
                // a port
                List<Rectangle<Terrain>> islands = new ArrayList<>();
                final Rectangle background = terrainFactory.getFromElement(size, size, () -> new WaterTerrain());

                return result;
            }
        };

    }

}

/*
 * //assigning the zone size for each zone final Map<MapZone, Integer> zonesSize
 * = new HashMap<>();
 * 
 * //generating each zone final Map<MapZone, Map<Coordinates, Case>> zones = new
 * HashMap<>(); //generating the angles
 * Arrays.asList(ComposedCardinalPoints.values()).forEach(p -> { private
 * interface MapZone{};
 * 
 * private enum CardinalPoint implements MapZone{ NORTH, EAST, SOUTH, WEST; }
 * 
 * private enum ComposedCardinalPoints implements MapZone{ NORTH_EAST,
 * SOUTH_EAST, SOUTH_WEST, NORTH_WEST; }
 * 
 * private enum CenterPosition implements MapZone { CENTER; } });
 */