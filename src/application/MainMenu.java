package application;

import javafx.application.Application;
import javafx.stage.Stage;
import startmenu.controller.MainController;
import startmenu.controller.MainControllerImpl;
import startmenu.model.ModelControllerImpl;
import startmenu.view.ViewController;
import startmenu.view.ViewControllerImpl;

/**
 * Class that starts the first menu.
 */
public class MainMenu extends Application {

    /**{@inheritDoc}**/@Override
    public void start(final Stage stage) throws Exception {
        MainController main = new MainControllerImpl(new ViewControllerImpl(stage), new ModelControllerImpl());
        main.showMenu();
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
