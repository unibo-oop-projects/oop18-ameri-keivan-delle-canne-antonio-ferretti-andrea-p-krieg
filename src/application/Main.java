package application;

import controller.MainController;
import controller.MainControllerImpl;
import javafx.application.Application;
import javafx.stage.Stage;
import model.ModelControllerImpl;
import sidemenu.top.TopSide;
import sidemenu.top.TopSideControllerImpl;
import view.ViewControllerImpl;
import view.objects.ImageFactoryWithCache;

/**
 *Class that starts the application.
 */
public class Main extends Application {

    @Override
    public void start(final Stage primaryStage) throws Exception {
        final MainController main = new MainControllerImpl(new ViewControllerImpl(primaryStage, new ImageFactoryWithCache()),
                new ModelControllerImpl());
        main.startGame();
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
