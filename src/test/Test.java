package test;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.IntStream;

import javafx.util.Pair;
import model.GameRules;
import model.LastAliveGameMode;
import model.managers.SkillTreeManagerImpl;
import model.map.GameMapFactoryImpl;
import model.map.ModifiableGameMap;
import model.objects.structures.Carpentry;
import model.objects.structures.CityImpl;
import model.objects.structures.Harbor;
import model.objects.structures.Level1Capital;
import model.objects.structures.Mine;
import model.objects.terrains.BasicTerrain;
import model.objects.terrains.MountainTerrain;
import model.objects.terrains.Terrain;
import model.objects.terrains.WaterTerrain;
import model.player.Player;
import model.player.PlayerImpl;
import model.races.ElvesRace;
import model.races.HumansRace;
import model.races.OrcsRace;
import newmodel.GameCommands;
import newmodel.GameCommandsImpl;
import util.Coordinates;
import util.Rectangle;
import util.RectangleImpl;

public class Test {
    private static final Pair<Integer, Integer> MAP_SIZE = new Pair<Integer, Integer>(12, 18);
    private static final String P1_NAME = "Antonio";
    private static final String P2_NAME = "Keivan";
    private static final String P3_NAME = "Andrea";
    private static final Coordinates P1_POSITION = new Coordinates(3, 3);
    private static final Coordinates P2_POSITION = new Coordinates(MAP_SIZE.getKey() - 3, MAP_SIZE.getValue() - 3);
    private static final Coordinates P3_POSITION = new Coordinates(3, MAP_SIZE.getValue() - 3);

    private GameCommands game;
    private List<Player> players;
    private Map<Player, Coordinates> capitals;

    @org.junit.Before
    public void before() {
        final GameRules rules = LastAliveGameMode.getLastAliveGameMode();
        this.players = new ArrayList<>();
        this.capitals = new HashMap<>();
        players.add(new PlayerImpl(P1_NAME, 1, new HumansRace(), rules.generateObjective()));
        players.add(new PlayerImpl(P2_NAME, 2, new OrcsRace(), rules.generateObjective()));
        players.add(new PlayerImpl(P3_NAME, 3, new ElvesRace(), rules.generateObjective()));
        capitals.put(players.get(0), P1_POSITION);
        capitals.put(players.get(1), P2_POSITION);
        capitals.put(players.get(2), P3_POSITION);

        // creates the map base
        Rectangle<Terrain> bg = new RectangleImpl<Terrain>(MAP_SIZE.getValue(), MAP_SIZE.getKey(),
                (p) -> new WaterTerrain());
        bg.setSubrectangle(new Coordinates(2, 2),
                new RectangleImpl<Terrain>(MAP_SIZE.getValue() - 2, MAP_SIZE.getKey() - 2, (p) -> new BasicTerrain()));
        Map<Coordinates, Terrain> base = bg.toMap();
        base.put(new Coordinates(P3_POSITION.getX() + 2, P3_POSITION.getY() - 2), new MountainTerrain());

        final ModifiableGameMap map = new GameMapFactoryImpl().getEmptyMapFromBackground(base, MAP_SIZE);
        // set the structures
        map.setStructure(new Coordinates(P1_POSITION.getX() + 2, P1_POSITION.getY() + 2), new Mine());
        map.setStructure(new Coordinates(P2_POSITION.getX() - 2, P2_POSITION.getY() - 2), new Carpentry());
        map.setStructure(new Coordinates(P2_POSITION.getX() + 1, P2_POSITION.getY() + 1),
                new Harbor(new SkillTreeManagerImpl(players)));
        map.setStructure(new Coordinates(MAP_SIZE.getKey() / 2, MAP_SIZE.getValue() / 2), new CityImpl(Optional.empty()));

        // set the capitals
        map.setStructure(this.capitals.get(players.get(0)), new Level1Capital(Optional.of(players.get(0))));
        map.setStructure(this.capitals.get(players.get(1)), new Level1Capital(Optional.of(players.get(1))));
        map.setStructure(this.capitals.get(players.get(2)), new Level1Capital(Optional.of(players.get(2))));
        this.game = new GameCommandsImpl(players, map, rules);
    }

    @org.junit.Test
    public void wholeGameTest() {
        //turn of
        assertEquals(game.getCurrentPlayer(), players.get(0));
        assertFalse(game.canCreateUnitFromCity(game.getPossibleUnit().get(0), P2_POSITION));
        assertTrue(game.getUnit(P1_POSITION).isPresent());
        IntStream.range(0, players.size()).forEach(p -> { // creating the first unit for each player
            Player actual = players.get(p);
            assertEquals(game.getCurrentPlayer(), actual);
            assertTrue(game.canCreateUnitFromCity(game.getPossibleUnit().get(0), this.capitals.get(actual)));
            game.createUnitFromCity(game.getPossibleUnit().get(0), this.capitals.get(actual));
            game.nextTurn();
        });
        
        assertFalse(game.canCreateUnitFromCity(game.getPossibleUnit().get(0), P1_POSITION));
        assertTrue(game.getValidUnitAttacks(P1_POSITION).isEmpty());
        assertTrue(game.getValidUnitMovements(P1_POSITION).isEmpty());
        game.nextTurn();
        assertEquals(game.getCurrentPlayer(), players.get(1));
        assertTrue(game.canCreateUnitFromCity(game.getPossibleUnit().get(0), P2_POSITION));
        game.createUnitFromCity(game.getPossibleUnit().get(0), P2_POSITION);
        game.nextTurn();
        assertEquals(game.getCurrentPlayer(), players.get(3));
        assertTrue(game.canCreateUnitFromCity(game.getPossibleUnit().get(0), P3_POSITION));
        game.createUnitFromCity(game.getPossibleUnit().get(0), P3_POSITION);
        game.nextTurn();

    }
}
