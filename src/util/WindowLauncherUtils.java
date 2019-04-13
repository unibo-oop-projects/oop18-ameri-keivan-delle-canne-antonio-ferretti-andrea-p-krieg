package util;

import java.util.List;

import controller.BottomSideMenuController;
import controller.BottomSideMenuControllerImpl;
import controller.MainControllerObserver;
import controller.MainControllerObserverImpl;
import controller.MapController;
import controller.OverlayViewController;
import controller.OverlayViewControllerImpl;
import controller.TopSideMenuController;
import javafx.stage.Stage;
import model.player.Player;
import newmodel.GameCommandsUsingSelection;
import newmodel.GameCommandsUsingSelectionImpl;
import startgamemenu.controller.StartGameMenuController;
import startgamemenu.controller.StartGameMenuControllerImpl;
import startgamemenu.model.StartGameMenuModelImpl;
import startgamemenu.view.StartGameMenuViewImpl;
import startmenu.controller.MainController;
import startmenu.controller.MainControllerImpl;
import startmenu.model.ModelControllerImpl;
import startmenu.view.ViewControllerImpl;
import view.BottomSideMenuView;
import view.BottomSideMenuViewImpl;
import view.MainViewImpl;
import view.MapView;
import view.OverlayView;
import view.TopSideMenuView;

public class WindowLauncherUtils {
    public static void mainMenu(final Stage stage) {//TODO fare costruttore view a cui si passa stage
        MainController main = new MainControllerImpl(stage, new ViewControllerImpl(stage), new ModelControllerImpl());
        main.showMenu();
    }

    public static void playerSelectMenuLaucnher(final Stage stage) {//TODO fare costruttore view a cui si passa stage
        final int defaulInitialPlayers = 2;
        final StartGameMenuController menu = new StartGameMenuControllerImpl(stage, new StartGameMenuViewImpl(stage),
                new StartGameMenuModelImpl(defaulInitialPlayers));
        menu.showMenu();
    }

    public static void gameWithSideMenu(final Stage stage, final List<Player> players) {
        GameCommandsUsingSelection model = new GameCommandsUsingSelectionImpl(players);
        TopSideMenuView topSideMenuView = new TopSideMenuView();
        BottomSideMenuView bottomSideMenuView = new BottomSideMenuViewImpl();
        OverlayView overlayView = new OverlayView();
        MapView mapView = new MapView();

        OverlayViewController overlayViewController = new OverlayViewControllerImpl(overlayView);
        TopSideMenuController topSideMenuController = new TopSideMenuController(topSideMenuView, model,
                overlayViewController);
        topSideMenuView.setMenuController(topSideMenuController);
        BottomSideMenuController bottomSideMenuController = new BottomSideMenuControllerImpl(bottomSideMenuView, model);
        bottomSideMenuView.setMenuController(bottomSideMenuController);
        MapController mapController = new MapController(mapView, model);
        mapView.setController(mapController);

        final MainControllerObserver main = new MainControllerObserverImpl(
                new MainViewImpl(stage, topSideMenuView, bottomSideMenuView, mapView));
        main.addController(mapController);
        main.addController(topSideMenuController);
        main.addController(bottomSideMenuController);
        topSideMenuController.addObserver(main);
        bottomSideMenuController.addObserver(main);
        mapController.addObserver(main);
        model.nextTurn();
        main.update();
    }
}
