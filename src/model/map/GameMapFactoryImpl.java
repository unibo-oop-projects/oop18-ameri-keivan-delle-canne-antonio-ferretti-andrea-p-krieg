package model.map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import model.CaseFactory;
import model.CaseFactoryImpl;
import model.objects.structures.Capital;
import model.objects.structures.CapitalImpl;
import model.objects.structures.Carpentry;
import model.objects.structures.City;
import model.objects.structures.CityImpl;
import model.objects.structures.Mine;
import model.objects.structures.Harbor;
import model.objects.structures.Structure;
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
    public GameMapWithCommands GameMapWithIslands(final int size, final Set<Player> players) {
        return new AbstractGameMapWithCommands(size) {

            @Override
            protected Map<Coordinates, Case> generateGameMap() {
                final Map<Coordinates, Case> result = new HashMap<>();
                final CaseFactory caseFactory = new CaseFactoryImpl();
                final int playerSpaceSize = size / 2;
                final RectangleFactory<Terrain> terrainFactory = new RectangleFactoryImpl<>();
                final RectangleFactory<Case> cellFactory = new RectangleFactoryImpl<>();

                // creating a capital for each player
                final List<Capital> capitals = players.stream().map(p -> new CapitalImpl(p))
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
                        // set the island position
                        int sideOffset = randomBetween(minOffset, maxOffset);
                        int heightOffset = randomBetween(minOffset, maxOffset);
                        int remainingWidth = background.width() - i - sideOffset - 1;
                        int remainingHeight = background.height() - j - heightOffset - 1;
                        int height = min(randomBetween(minIslandHeight, maxIslandHeight), remainingHeight);
                        int width = min(randomBetween(minIslandWidth, maxIslandWidth), remainingWidth);
                        Coordinates edge = new CoordinatesImpl(i + sideOffset, j + heightOffset);

                        // generate the island
                        // TODO differenciate terrain type on the island
                        Rectangle<Case> island = cellFactory.getFromElement(height, width,
                                (p) -> caseFactory.getEmptyCase(new BasicTerrain()));

                        // put capitals on the island
                        if (!capitals.isEmpty()) {
                            island.get(new CoordinatesImpl(island.width() / 2, island.height() / 2))
                                    .setStructure(capitals.remove(0));
                        }

                        // generate the structures
                        int structuresToGenerate = randomBetween(minStructures, maxStructures);
                        // TODO make this extendible, for each structure, not only for carpentry
                        generateStructuresOnSquare(island, () -> new Carpentry(), structuresToGenerate);

                        // adding the new island to the map
                        background.setSubrectangle(edge, island);
                        // setting ports, 2 to 3
                        //TODO make port position random
                        background.get(sum(edge, new CoordinatesImpl(island.width(), island.height())))
                                .setStructure(new Harbor());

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

            private void generateStructuresOnSquare(final Rectangle<Case> island,
                    final Supplier<Structure> structureSupplier, final int structuresToGenerate) {
                Stream.generate(() -> new CoordinatesImpl(randomBetween(0, island.width() - 1),
                        randomBetween(0, island.height() - 1))).distinct()
                        .filter(c -> !island.get(c).getStructure().isPresent())
                        .filter(c -> structureSupplier.get().canBeBuilt(island.get(c).getTerrain()))
                        .limit(structuresToGenerate).forEach(c -> {
                            island.get(c).setStructure(structureSupplier.get());
                        });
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
                final List<Capital> capitals = players.stream().map(p -> new CapitalImpl(p))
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
                            island.get(new CoordinatesImpl(island.width() / 2, island.height() / 2))
                                    .setStructure(capitals.remove(0));
                        }
                        int structuresToGenerate = randomBetween(minStructures, maxStructures);
                        final int nextGeneration = randomBetween(1, structuresToGenerate);
                        structuresToGenerate -= nextGeneration;
                        // generate casual structures on the background, to be replaced with expandable
                        // the position in wich the structures will be placed
                        Iterator<CoordinatesImpl> positions = Stream
                                .generate(() -> new CoordinatesImpl(randomBetween(0, island.width() - 1),
                                        randomBetween(0, island.height() - 1)))
                                .distinct().limit(structuresToGenerate).iterator();
                        // wood//instead foreach resource do this while number of structures > 0
                        IntStream.range(0, randomBetween(0, nextGeneration) + 1).forEach(n -> {
                            if (positions.hasNext()) {// TODO modify
                                island.get(positions.next()).setStructure(new Carpentry());
                            }
                        });
                        // gold
                        if (structuresToGenerate > 0) {
                            final int nextGeneration1 = structuresToGenerate > 1
                                    ? randomBetween(1, structuresToGenerate)
                                    : 1;
                            IntStream.range(0, randomBetween(0, nextGeneration1) + 1).forEach(n -> {
                                if (positions.hasNext()) {// TODO modify
                                    island.get(positions.next()).setStructure(new Mine());
                                }
                            });
                        }
                        // adding the new island to the map
                        background.setSubrectangle(edge, island);
                        // setting ports, 2 to 3
                        background.get(sum(edge, new CoordinatesImpl(island.width(), island.height())))
                                .setStructure(new Harbor());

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
