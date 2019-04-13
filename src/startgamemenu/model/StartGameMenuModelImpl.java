package startgamemenu.model;

import java.lang.reflect.Constructor;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import com.sun.java.swing.plaf.windows.WindowsOptionPaneUI;

import application.Main;
import controller.BottomSideMenuController;
import controller.BottomSideMenuControllerImpl;
import controller.MainControllerObserver;
import controller.MainControllerObserverImpl;
import controller.MapController;
import controller.OverlayViewController;
import controller.OverlayViewControllerImpl;
import controller.TopSideMenuController;
import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import javafx.stage.Stage;
import model.LastStandingObjective;
import model.player.Player;
import model.player.PlayerImpl;
import model.races.Race;
import newmodel.GameCommandsUsingSelection;
import newmodel.GameCommandsUsingSelectionImpl;
import util.WindowLauncherUtils;
import view.BottomSideMenuView;
import view.BottomSideMenuViewImpl;
import view.MainViewImpl;
import view.MapView;
import view.OverlayView;
import view.TopSideMenuView;

/**
 * model.
 *
 */
public class StartGameMenuModelImpl implements StartGameMenuModel {

    private static final int INITIAL_PLAYERS = 2;
    private static final int MINIMUM_PLAYERS = 2;
    private static final int MAXIMUM_PLAYERS = 4;

    private final Main main;
//    private final startmenu.model.ModelController menuModel;
    private int numberOfPlayers;
    private final List<Player> players;
    private final List<Race> races;

    /**
     * @param numberOfPlayers numero di giocatori
     * 
     * @param model           the model which gives informations about the GameMode
     */
    public StartGameMenuModelImpl(final int numberOfPlayers/* , final startmenu.model.ModelController model */) {
        this.numberOfPlayers = numberOfPlayers;
        players = new LinkedList<>();
        this.races = getRace();
        this.main = new Main();
//        this.menuModel = model;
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

    /** {@inheritDoc} **/
    @Override
    public void setCurrentPlayers(final int currentPlayers) {
        if (this.numberOfPlayers > currentPlayers) {
            players.stream().filter(p -> p.getId() > currentPlayers).forEach(p -> players.remove(p));
            System.out.println(numberOfPlayers);
            System.out.println(currentPlayers);
            System.out.println(players.size());
        }
        this.numberOfPlayers = currentPlayers;
    }

    /** {@inheritDoc} **/
    @Override
    public int getPlayerNumber() {
        return this.numberOfPlayers;
    }

    /** {@inheritDoc} **/
    @Override
    public int getMinimumPlayers() {
        return MINIMUM_PLAYERS;
    }

    /** {@inheritDoc} **/
    @Override
    public int getMaximumPlayers() {
        return MAXIMUM_PLAYERS;
    }

    /** {@inheritDoc} **/
    @Override
    public List<Player> getPlayers() {
        return this.players;
    }

    /** {@inheritDoc} **/
    @Override
    public List<String> getRaceNameList() {
        return races.stream().map(r -> r.getRaceName()).collect(Collectors.toList());
    }

    /** {@inheritDoc} **/
    @Override
    public boolean canStart() {
        return this.players.size() == numberOfPlayers;
    }

    /** {@inheritDoc} **/
    @Override
    public boolean canAddThePlayer(final int id, final String name, final String raceName) {
        if (players.stream().map(p -> p.getName()).anyMatch(n -> n.equals(name))
                || players.stream().map(p -> p.getRace().getRaceName()).anyMatch(n -> n.equals(raceName))) {
            return false;
        }
        this.players.add(new PlayerImpl(name, id + 1,
                races.stream().filter(r -> r.getRaceName().equals(raceName)).findFirst().get(),
                new LastStandingObjective()));
        // TODO get initialValues and the Objective based on the GameMode selected and
        // its relative GameRules
        return true;
    }

    /** {@inheritDoc} **/
    @Override
    public void startGame() {
        if (this.canStart()) {
            try {
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalStateException();
        }
    }

//    private void start() {
//        GameCommandsUsingSelection model = new GameCommandsUsingSelectionImpl(this.players);
//        TopSideMenuView topSideMenuView = new TopSideMenuView();
//        BottomSideMenuView bottomSideMenuView = new BottomSideMenuViewImpl();
//        OverlayView overlayView = new OverlayView();
//        MapView mapView = new MapView();
//
//        OverlayViewController overlayViewController = new OverlayViewControllerImpl(overlayView);
//        TopSideMenuController topSideMenuController = new TopSideMenuController(topSideMenuView, model,
//                overlayViewController);
//        topSideMenuView.setMenuController(topSideMenuController);
//        BottomSideMenuController bottomSideMenuController = new BottomSideMenuControllerImpl(bottomSideMenuView, model);
//        bottomSideMenuView.setMenuController(bottomSideMenuController);
//        MapController mapController = new MapController(mapView, model);
//        mapView.setController(mapController);
//
//        final MainControllerObserver main = new MainControllerObserverImpl(
//                new MainViewImpl(new Stage(), topSideMenuView, bottomSideMenuView, mapView));
//        main.addController(mapController);
//        main.addController(topSideMenuController);
//        main.addController(bottomSideMenuController);
//        topSideMenuController.addObserver(main);
//        bottomSideMenuController.addObserver(main);
//        mapController.addObserver(main);
//        model.nextTurn();
//        main.update();
//    }

}
