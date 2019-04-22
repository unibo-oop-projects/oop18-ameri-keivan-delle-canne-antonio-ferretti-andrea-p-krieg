package application;

import java.util.List;

import controller.BottomSideMenuController;
import controller.BottomSideMenuControllerImpl;
import controller.MainControllerObserver;
import controller.MainControllerObserverImpl;
import controller.OverlayViewController;
import controller.OverlayViewControllerImpl;
import controller.TopSideMenuController;
import controller.map.MapControllerImpl;
import controller.selection.SelectionController;
import controller.selection.SelectionControllerImpl;
import javafx.application.Application;
import javafx.stage.Stage;
import model.player.Player;
import newmodel.GameCommandsImpl;
import newmodel.GameCommandsUsingSelection;
import newmodel.GameCommandsUsingSelectionImpl;
import view.BottomSideMenuView;
import view.BottomSideMenuView;
import view.MainViewImpl;
import view.OverlayView;
import view.TopSideMenuView;
import view.map.MapView;

/**
 * Class that starts the application.
 */
public class Main extends Application {

    /**{@inheritDoc}**/@Override
    public void start(final Stage primaryStage) throws Exception {
//        final MainController mainC = new MainControllerImpl(
//                new ViewControllerImpl(primaryStage, new ImageFactoryWithCache()), new GameCommandsUsingSelectionImpl());
//        mainC.startGame();
//        GameCommandsUsingSelection model = new GameCommandsUsingSelectionImpl();
        TopSideMenuView topSideMenuView = new TopSideMenuView();
        BottomSideMenuView bottomSideMenuView = new BottomSideMenuView();
        OverlayView overlayView = new OverlayView();
        MapView mapView = new MapView();

        OverlayViewController overlayViewController = new OverlayViewControllerImpl(overlayView);
//        TopSideMenuController topSideMenuController = new TopSideMenuController(topSideMenuView, model, overlayViewController);
//        topSideMenuView.setMenuController(topSideMenuController);
//        BottomSideMenuController bottomSideMenuController = new BottomSideMenuControllerImpl(bottomSideMenuView, model);
//        bottomSideMenuView.setMenuController(bottomSideMenuController);
//        MapController mapController = new MapController(mapView, model);
//        mapView.setController(mapController);

//        final MainControllerObserver main = new MainControllerObserverImpl(
//                new MainViewImpl(primaryStage.geth, topSideMenuView, bottomSideMenuView, mapView));
//        main.addController(mapController);
//        main.addController(topSideMenuController);
//        main.addController(bottomSideMenuController);
//        topSideMenuController.addObserver(main);
//        bottomSideMenuController.addObserver(main);
//        mapController.addObserver(main);
//        model.nextTurn();
//        main.update();
    }

    /**
     * The main method.
     * 
     * @param args not used
     */
    public static void main(final String[] args) {
        launch(args);
    }

}
