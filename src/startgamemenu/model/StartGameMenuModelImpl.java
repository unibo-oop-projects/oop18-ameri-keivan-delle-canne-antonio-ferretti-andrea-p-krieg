package startgamemenu.model;

import java.lang.reflect.Constructor;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import application.Main;
import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import javafx.stage.Stage;
import model.LastStandingObjective;
import model.player.Player;
import model.player.PlayerImpl;
import model.races.Race;

/**
 * model.
 *
 */
public class StartGameMenuModelImpl implements StartGameMenuModel {

    private static final int INITIAL_PLAYERS = 2;

    private final Main main;
//    private final startmenu.model.ModelController menuModel;
    private int numberOfPlayers;
    private final List<Player> players;
    private final List<Race> races;

    /**
     * @param numberOfPlayers numero di giocatori
     * 
     * @param model the model which gives informations about the GameMode
     */
    public StartGameMenuModelImpl(final int numberOfPlayers/*, final startmenu.model.ModelController model*/) {
        this.numberOfPlayers = numberOfPlayers;
        players = new LinkedList<>();
        this.races = getRace();
        this.main = new Main();
//        this.menuModel = model;
        try (ScanResult scanResult = new ClassGraph().enableAllInfo().whitelistPackages("model.objects").scan()) {
            ClassInfoList widgetClasses = scanResult.getClassesImplementing("model.objects.GameObject");
            List<String> widgetClassNames = widgetClasses.getNames();
            System.out.println(widgetClassNames);
        }
    }

    private List<Race> getRace() {
        final List<Race> racesList = new LinkedList<>();
        try (ScanResult scanResult = new ClassGraph().enableAllInfo().whitelistPackages("model.races").scan()) {
            ClassInfoList widgetClasses = scanResult.getClassesImplementing("model.races.Race");
            List<String> widgetClassNames = widgetClasses.getNames();
            widgetClassNames.remove("model.races.RaceImpl");

            widgetClassNames.forEach(i -> {
                try {
                    final Class<?> clazz = Class.forName(i);
                    final Object object = clazz.newInstance();
                    racesList.add((Race) object);
                } catch (ClassNotFoundException e) {
                    throw new IllegalAccessError();
                } catch (InstantiationException | IllegalAccessException e) {
                    e.printStackTrace();
                }
            });
        }
        return racesList;
    }

    @Override
    public void setCurrentPlayers(final int currentPlayers) {
        if (currentPlayers < this.numberOfPlayers) {
            players.stream().filter(p -> p.getId() > currentPlayers).peek(players::remove);
        }
        this.numberOfPlayers = currentPlayers;
    }

    @Override
    public int getPlayerNumber() {
        return this.numberOfPlayers;
    }

    @Override
    public List<Player> getPlayers() {
        return this.players;
    }

    @Override
    public List<String> getRaceNameList() {
        return races.stream().map(r -> r.getRaceName()).collect(Collectors.toList());
    }

    @Override
    public boolean canStart(final int currentPlayers) {
        return this.players.size() == currentPlayers;
    }

    @Override
    public boolean canAddThePlayer(final int id, final String name, final String raceName) {
        if (players.stream().map(p -> p.getName()).anyMatch(n -> n.equals(name))
                || players.stream().map(p -> p.getRace().getRaceName()).anyMatch(n -> n.equals(raceName))) {
            return false;
        }
        this.players.add(new PlayerImpl(name, id + 1,
                races.stream().filter(r -> r.getRaceName().equals(raceName)).findFirst().get(),
                new LastStandingObjective(), id));
        // TODO get initialValues and the Objective based on the GameMode selected and
        // its relative GameRules
        return true;
    }

    @Override
    public void startGame() {
        if (this.canStart(numberOfPlayers)) {
            try {
                this.main.start(new Stage());
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            // TODO Keivan: handle the response on a bad Start Game call.
        }
    }

}
