package test;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.google.common.collect.Maps;

import javafx.util.Pair;
import model.GameRules;
import model.LastAliveGameMode;
import model.managers.SkillTreeManager;
import model.managers.SkillTreeMenagerImpl;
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
import model.player.skilltree.SkillTreeAttribute;
import model.races.ElvesRace;
import model.races.HumansRace;
import model.races.OrcsRace;
import newmodel.GameCommands;
import newmodel.GameCommandsImpl;
import util.Coordinates;
import util.Rectangle;
import util.RectangleImpl;

public class WholeGameTest {
    private static final Pair<Integer, Integer> MAP_SIZE = new Pair<Integer, Integer>(12, 18);
    private static final String P1_NAME = "Antonio";
    private static final String P2_NAME = "Keivan";
    private static final String P3_NAME = "Andrea";
    private static final Coordinates P1_POSITION = new Coordinates(3, 3);
    private static final Coordinates P2_POSITION = new Coordinates(MAP_SIZE.getKey() - 3, MAP_SIZE.getValue() - 3);
    private static final Coordinates P3_POSITION = new Coordinates(3, MAP_SIZE.getValue() - 3);

    private GameCommands game;

    @org.junit.Before
    public void before() {
        final GameRules rules = LastAliveGameMode.getLastAliveGameMode();
        final List<Player> players = new ArrayList<>();
        players.add(new PlayerImpl(P1_NAME, 1, new HumansRace(), rules.generateObjective()));
        players.add(new PlayerImpl(P2_NAME, 2, new OrcsRace(), rules.generateObjective()));
        players.add(new PlayerImpl(P2_NAME, 2, new ElvesRace(), rules.generateObjective()));
        // creates the map base
        Rectangle<Terrain> bg = new RectangleImpl<Terrain>(MAP_SIZE.getValue(), MAP_SIZE.getKey(),
                (p) -> new WaterTerrain());
        bg.setSubrectangle(new Coordinates(2, 2),
                new RectangleImpl<Terrain>(MAP_SIZE.getValue() - 2, MAP_SIZE.getKey() - 2, (p) -> new BasicTerrain()));
        Map<Coordinates, Terrain> base = bg.toMap();
        base.put(new Coordinates(P3_POSITION.getX() + 2, P3_POSITION.getY() - 2), new MountainTerrain());

        final ModifiableGameMap map = new GameMapFactoryImpl().getEmptyMapFromBackground(base, MAP_SIZE);
        //set the structures
        map.setStructure(new Coordinates(P1_POSITION.getX() + 2, P1_POSITION.getY() + 2), new Mine());
        map.setStructure(new Coordinates(P2_POSITION.getX() - 2, P2_POSITION.getY() - 2), new Carpentry());
        map.setStructure(new Coordinates(P2_POSITION.getX() + 1, P2_POSITION.getY() + 1),
                new Harbor(new SkillTreeMenagerImpl(players)));
        map.setStructure(new Coordinates(MAP_SIZE.getKey() / 2, MAP_SIZE.getValue() / 2), new CityImpl());

        // set the capitals
        map.setStructure(P1_POSITION, new Level1Capital(Optional.of(players.get(0))));
        map.setStructure(P2_POSITION, new Level1Capital(Optional.of(players.get(1))));
        map.setStructure(P3_POSITION, new Level1Capital(Optional.of(players.get(2))));
        this.game = new GameCommandsImpl(players, map, rules);
    }

    @org.junit.Test
    private void wholeGameTest() {
        //TODO test
    }
}
