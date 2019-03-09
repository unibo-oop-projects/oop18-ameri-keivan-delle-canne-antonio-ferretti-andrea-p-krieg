package model.map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import model.CaseFactory;
import model.CaseFactoryImpl;
import model.objects.structures.City;
import model.objects.structures.CityImpl;
import model.objects.structures.GoldProducer;
import model.objects.structures.ShipProducer;
import model.objects.structures.Structure;
import model.objects.structures.WoodProducer;
import model.objects.terrains.BasicTerrain;
import model.objects.terrains.Terrain;
import model.objects.terrains.WaterTerrain;
import model.player.Player;
import util.Coordinates;
import util.CoordinatesImpl;
import util.Rectangle;
import util.RectangleFactory;
import util.RectangleFactoryImpl;
import util.RectangleImpl;
import static java.lang.Math.min;
import static java.lang.Math.max;
import static util.Coordinates.sum;

/**
 * {@link GameMapFactory}.
 */
public class GameMapFactoryImpl implements GameMapFactory {

    @Override
    public GameMapWithCommands getBasicGameMap(final int size) {
        return new AbstractGameMapWithCommands(size) {

            @Override
            protected Map<Coordinates, Case> generateGameMap() {
                return new RectangleImpl<Case>(size, size, (p) -> new CaseImpl(new BasicTerrain())).toMap();
            }
        };
    }

    @Override
    public GameMapWithCommands getMapFromTerrainAndStructures(final int size, final Set<Player> players,
            final Map<Terrain, Map<Structure, Integer>> terrainOrganization) {
        return new AbstractGameMapWithCommands(size) {

            @Override
            protected Map<Coordinates, Case> generateGameMap() {
                final Map<Coordinates, Case> result = new HashMap<>();
                final CaseFactory caseFactory = new CaseFactoryImpl();
                final int playerSpaceSize = size / 2;
                final RectangleFactory<Terrain> terrainFactory = new RectangleFactoryImpl<>();
                final RectangleFactory<Case> cellFactory = new RectangleFactoryImpl<>();

                // creating a capital for each player
                final List<City> capitals = players.stream().map(p -> new CityImpl(Optional.of(p)))
                        .collect(Collectors.toList());
                // generating the map terrain
                // generating the islands, those will be sourrounded with one layer of water and
                // a port
                List<Rectangle<Terrain>> islands = new ArrayList<>();
                int maxIslandHeight = 7;
                int maxIslandWidth = 7;
                int minIslandHeight = 5;
                int minIslandWidth = 5;
                int minOffset = 1;
                int maxOffset = 2;
                int maxPorts = 3;
                int minPorts = 2;
                int minStructures = 2;
                int maxStructures = 3;
                // generate the islands with random dimension between max area and a min area,
                // considering a max total area wich has to be > than the sum of all the max
                // area
                // islands have to be placed in random points calculated considering distance
                // from the previously placed, divide the map in rectangles, calculate random
                // point in a random rectangle, calculate biggest square, recalculate max area,
                // calculate random point in one of the new square, generate island to fit in
                final Rectangle<Case> background = cellFactory.getFromElement(size, size,
                        (p) -> caseFactory.getEmptyCase(new WaterTerrain()));
                for (int i = 0; i < background.width() - (minIslandWidth + maxOffset); i++) {
                    int topWidth = 0;
                    for (int j = 0; j < background.height() - (minIslandHeight + maxOffset); j++) {
                        int sideOffset = randomBetween(minOffset, maxOffset);
                        int heightOffset = randomBetween(minOffset, maxOffset);
                        int remainingWidth = background.width() - i - sideOffset - 1;
                        int remainingHeight = background.height() - j - heightOffset - 1;
                        int height = min(randomBetween(minIslandHeight, maxIslandHeight), remainingHeight);
                        int width = min(randomBetween(minIslandWidth, maxIslandWidth), remainingWidth);
                        Coordinates edge = new CoordinatesImpl(i + sideOffset, j + heightOffset);
                        Rectangle<Case> island = cellFactory.getFromElement(height, width,
                                (p) -> caseFactory.getEmptyCase(new BasicTerrain()));
                        // put capitals on the island
                        if (!capitals.isEmpty()) {
                            island.get(new CoordinatesImpl(island.height() / 2, island.width() / 2))
                                    .setStructure(capitals.remove(0));
                        }
                        // generate casual structures on the background, to be replaced with expandable
                        // wood
                        IntStream.generate(() -> randomBetween(0, island.width()))// to improve, make sure those are all
                                                                                  // different
                                .limit(randomBetween(minStructures, maxStructures))
                                .mapToObj(x -> new CoordinatesImpl(x, randomBetween(0, island.height()))).forEach(p -> {
                                    island.get(p).setStructure(new WoodProducer());
                                });

                        // gold
                        IntStream.generate(() -> randomBetween(0, island.width()))// to improve, make sure those are all
                                                                                  // different
                                .limit(randomBetween(minStructures, maxStructures))
                                .mapToObj(x -> new CoordinatesImpl(x, randomBetween(0, island.height()))).forEach(p -> {
                                    island.get(p).setStructure(new GoldProducer());
                                });
                        //adding the new island to the map
                        background.setSubrectangle(edge, island);
                        // setting ports, 2 to 3
                        background.get(sum(edge, new CoordinatesImpl(island.height(), island.width() - 2)))
                                .setStructure(new ShipProducer());
                        background.get(sum(edge, new CoordinatesImpl(island.height() + 2, island.width())))
                                .setStructure(new ShipProducer());

                        topWidth = max(topWidth, width);
                        j += island.height();

                    }
                    i += topWidth;
                }

                // put capitals on the background

                // generate casual structures on the background
                /*
                 * Rectangle<Case> builtBg = new
                 * RectangleFactoryImpl<Case>().getFromElement(size, size, (p) ->
                 * caseFactory.getEmptyCase(background.get(p).getTerrain())); return
                 * builtBg.toMap();
                 */
                return background.toMap();
            }
        };

    }

    private int randomBetween(final int min, final int max) {
        Random rand = new Random();
        return rand.nextInt(max - min) + min;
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