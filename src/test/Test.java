package test;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.IntStream;

import javafx.util.Pair;
import model.GameCommands;
import model.GameCommandsImpl;
import model.gamerules.GameRules;
import model.gamerules.LastAliveGameMode;
import model.managers.SkillTreeManagerImpl;
import model.map.GameMapFactoryImpl;
import model.map.ModifiableGameMap;
import model.objects.structures.Carpentry;
import model.objects.structures.CityImpl;
import model.objects.structures.Harbor;
import model.objects.structures.Level1Capital;
import model.objects.structures.Mine;
import model.objects.structures.VehicleProducer;
import model.objects.terrains.BasicTerrain;
import model.objects.terrains.MountainTerrain;
import model.objects.terrains.Terrain;
import model.objects.terrains.WaterTerrain;
import model.objects.unit.Unit;
import model.player.Player;
import model.player.PlayerImpl;
import model.races.HumansRace;
import model.races.OrcsRace;
import model.resources.BasicResources;
import util.Coordinates;
import util.rectangle.Rectangle;
import util.rectangle.RectangleImpl;

/**
 * Class for testing.
 */
public class Test {
    private static final Pair<Integer, Integer> MAP_SIZE = new Pair<Integer, Integer>(12, 18);
    private static final String P1_NAME = "Antonio";
    private static final String P2_NAME = "Andrea";
    private static final Coordinates P1_POSITION = new Coordinates(2, 2);
    private static final Coordinates P2_POSITION = new Coordinates(4, 2);
    private static final Coordinates MINE_POSITION = new Coordinates(2, 3);
    private static final Coordinates CARPENTRY_POSITION = new Coordinates(4, 3);
    private static final Coordinates HARBOR_POSITION = new Coordinates(3, 1);
    private static final Coordinates MOUNTAIN_POSITION = new Coordinates(3, 3);
    private static final Coordinates NEUTRAL_CITY_POSITION = new Coordinates(3, 2);
    private static final int INITIAL_VALUES = 250;

    private GameCommands game;
    private List<Player> players;
    private Map<Player, Coordinates> capitals;

    /**
     * initializes the game scenario(map, rules, players) to be tested.
     */
    @org.junit.Before
    public void before() {
        final GameRules rules = LastAliveGameMode.getLastAliveGameMode();
        this.players = new ArrayList<>();
        this.capitals = new HashMap<>();

        players.add(new PlayerImpl(P1_NAME, 1, new HumansRace(), rules.generateObjective()));
        players.add(new PlayerImpl(P2_NAME, 2, new OrcsRace(), rules.generateObjective()));
        capitals.put(players.get(0), P1_POSITION);
        capitals.put(players.get(1), P2_POSITION);

        // creates the map base
        final Rectangle<Terrain> bg = new RectangleImpl<Terrain>(MAP_SIZE.getValue(), MAP_SIZE.getKey(),
                (p) -> new WaterTerrain());
        bg.setSubrectangle(new Coordinates(2, 2),
                new RectangleImpl<Terrain>(MAP_SIZE.getValue() - 4, MAP_SIZE.getKey() - 4, (p) -> new BasicTerrain()));
        final Map<Coordinates, Terrain> base = bg.toMap();
        base.put(MOUNTAIN_POSITION, new MountainTerrain());

        final ModifiableGameMap map = new GameMapFactoryImpl().getEmptyMapFromBackground(base, MAP_SIZE);
        // set the structures
        map.setStructure(MINE_POSITION, new Mine());
        map.setStructure(CARPENTRY_POSITION, new Carpentry());
        map.setStructure(HARBOR_POSITION, new Harbor(new SkillTreeManagerImpl(players)));
        map.setStructure(NEUTRAL_CITY_POSITION, new CityImpl(Optional.empty()));

        // set the capitals
        map.setStructure(this.capitals.get(players.get(0)), new Level1Capital(Optional.of(players.get(0))));
        map.setStructure(this.capitals.get(players.get(1)), new Level1Capital(Optional.of(players.get(1))));
        this.game = new GameCommandsImpl(players, map, rules);
    }

    @org.junit.Test
    public void wholeGameTest() {
        game.nextTurn();
        // p1 turn
        Player actual = players.get(0);
        assertEquals(game.getCurrentPlayer(), actual);
        assertEquals(game.getCurrentPlayer(), actual);
        assertTrue(game.canCreateUnitFromCity(game.getPossibleUnit().get(0), this.capitals.get(actual)));
        game.createUnitFromCity(game.getPossibleUnit().get(0), this.capitals.get(actual));
        
    }

//    /**
//     * the test of a whole game, during the game some of restrictions are tested.
//     */
//    @org.junit.Test
//    public void wholeGameTest() {
//        // first turn
//        game.nextTurn();
//        assertEquals(game.getCurrentPlayer(), players.get(0));
//        IntStream.range(0, players.size()).forEach(p -> { // creating the first unit for each player
//            final Player actual = players.get(p);
//            assertEquals(game.getCurrentPlayer(), actual);
//            assertTrue(game.canCreateUnitFromCity(game.getPossibleUnit().get(0), this.capitals.get(actual)));
//            game.createUnitFromCity(game.getPossibleUnit().get(0), this.capitals.get(actual));
//            assertEquals(game.getResourceQuantityForPlayer(actual, BasicResources.GOLD),
//                    INITIAL_VALUES - game.getPossibleUnit().get(0).getCost().getCost().get().get(BasicResources.GOLD));
//            assertEquals(game.getResourceQuantityForPlayer(actual, BasicResources.WOOD),
//                    INITIAL_VALUES - game.getPossibleUnit().get(0).getCost().getCost().get().get(BasicResources.WOOD));
//            assertEquals(game.getResourceQuantityForPlayer(actual, BasicResources.POPULATION),
//                    0 + game.getPossibleUnit().get(0).getCost().getCost().get().get(BasicResources.POPULATION));
//            assertTrue(game.getValidUnitAttacks(this.capitals.get(actual)).isEmpty());
//            assertTrue(game.getValidUnitMovements(this.capitals.get(actual)).isEmpty());
//            game.nextTurn();
//        });
//        // second turn
//        // p1
//        assertEquals(game.getCurrentPlayer(), players.get(0));
//        // testing invalid movement
//        assertFalse(game.getValidUnitMovements(P1_POSITION).contains(HARBOR_POSITION));
//        try {
//            game.moveUnit(P1_POSITION, HARBOR_POSITION);
//            fail();
//        } catch (IllegalArgumentException e) {
//            e.printStackTrace();
//        }
//        assertEquals(game.getCurrentPlayer(), players.get(0));
//        // moving to mine position and testing it's not yet conquered
//        assertTrue(game.getValidUnitMovements(P1_POSITION).contains(MINE_POSITION));
//        System.out.println(game.getStructure(MINE_POSITION));
//        assertFalse(game.getStructure(MINE_POSITION).get().getOwner().isPresent());
//        game.moveUnit(P1_POSITION, MINE_POSITION);
//        assertFalse(game.getStructure(MINE_POSITION).get().getOwner().isPresent());
//        assertTrue(game.canCreateUnitFromCity(game.getPossibleUnit().get(0), P1_POSITION));
//        game.createUnitFromCity(game.getPossibleUnit().get(0), P1_POSITION);
//        game.nextTurn();
//        // p2
//        // moving to carpentry position
//        assertEquals(game.getCurrentPlayer(), players.get(1));
//        assertTrue(game.getValidUnitMovements(P2_POSITION).contains(CARPENTRY_POSITION));
//        game.moveUnit(P2_POSITION, CARPENTRY_POSITION);
//        assertTrue(game.canCreateUnitFromCity(game.getPossibleUnit().get(0), P2_POSITION));
//        game.createUnitFromCity(game.getPossibleUnit().get(0), P2_POSITION);
//        game.nextTurn();
//        // p1
//        assertEquals(game.getCurrentPlayer(), players.get(0));
//        // testing that the mine has been conquered
//        assertTrue(game.getStructure(MINE_POSITION).get().getOwner().isPresent());
//        assertTrue(game.getStructure(MINE_POSITION).get().getOwner().get()
//                .equals(game.getUnit(MINE_POSITION).get().getOwner().get()));
//        // going to conquer players
//        game.moveUnit(P1_POSITION, NEUTRAL_CITY_POSITION);
//        // ......one unit for each part
//        game.nextTurn();
//        // p2
//        assertEquals(game.getCurrentPlayer(), players.get(1));
//        // testing that the carpentry has been conquered
//        assertTrue(game.getStructure(CARPENTRY_POSITION).get().getOwner().isPresent());
//        assertTrue(game.getStructure(CARPENTRY_POSITION).get().getOwner().get()
//                .equals(game.getUnit(CARPENTRY_POSITION).get().getOwner().get()));
//        // testing harbor functioning
//        assertTrue(game.getValidUnitMovements(P2_POSITION).contains(HARBOR_POSITION));
//        final Unit oldUnit = game.getUnit(P2_POSITION).get();
//        game.moveUnit(P2_POSITION, HARBOR_POSITION);
//        assertEquals(game.getUnit(HARBOR_POSITION),
//                ((VehicleProducer) game.getStructure(HARBOR_POSITION).get()).getVehicle(oldUnit).getPassenger().get());
//        // going to conquer players
//        // ......with the unit that conquered the carpentry
//        game.nextTurn();
//        // p1
//        assertEquals(game.getCurrentPlayer(), players.get(2));
//        // checking that gold has been produced, upgrading the skilltree
////        assertTrue(game.getResources().get(((ResourceProducer)game.getStructure(MINE_POSITION).get()).getResource()).getQuantity());
//        // TODO check resources also for player 2, upgrade some skills, conquer players,
//        // check that conquered
//        // test the decent of the unit from a vehicle
//        // players units are removed and structures pass to conqueror, end the game and
//        // check for winner
//    }
}
