package application;

import controller.MainController;
import controller.MainControllerImpl;
import controller.MainControllerObserver;
import controller.MainControllerObserverImpl;
import controller.MapController;
import controller.TopSideMenuController;
import javafx.application.Application;
import javafx.stage.Stage;
import model.ModelController;
import model.ModelControllerImpl;
import sidemenu.bottom.BottomSideMenuController;
import sidemenu.bottom.BottomSideMenuControllerImpl;
import sidemenu.bottom.BottomSideMenuView;
import sidemenu.bottom.BottomSideMenuViewImpl;
import sidemenu.top.TopSide;
import sidemenu.top.TopSideController;
import sidemenu.top.TopSideControllerImpl;
import view.MainViewImpl;
import view.MapView;
import view.TopSideMenuView;
import view.ViewControllerImpl;
import view.objects.ImageFactoryWithCache;

/**
 * Class that starts the application.
 */
public class Main extends Application {

    @Override
    public void start(final Stage primaryStage) throws Exception {
//        final MainController mainC = new MainControllerImpl(
//                new ViewControllerImpl(primaryStage, new ImageFactoryWithCache()), new ModelControllerImpl());
//        mainC.startGame();
        ModelController model = new ModelControllerImpl();
        TopSideMenuView topSideMenuView = new TopSideMenuView();
        BottomSideMenuView bottomSideMenuView = new BottomSideMenuViewImpl();
        MapView mapView = new MapView();
        TopSideMenuController topSideMenuController = new TopSideMenuController(topSideMenuView, model);
        topSideMenuView.setMenuController(topSideMenuController);
        BottomSideMenuController bottomSideMenuController = new BottomSideMenuControllerImpl(bottomSideMenuView, model);
        bottomSideMenuView.setMenuController(bottomSideMenuController);
        MapController mapController = new MapController(mapView, model);
        mapView.setController(mapController);

        final MainControllerObserver main = new MainControllerObserverImpl(
                new MainViewImpl(primaryStage, topSideMenuView, bottomSideMenuView, mapView));
        main.addController(mapController);
        main.addController(topSideMenuController);
        main.addController(bottomSideMenuController);
        main.update();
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
