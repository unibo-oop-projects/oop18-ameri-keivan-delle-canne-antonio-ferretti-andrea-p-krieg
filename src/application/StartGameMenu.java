package application;

import javafx.application.Application;
import javafx.stage.Stage;
import startgamemenu.controller.StartGameMenuController;
import startgamemenu.controller.StartGameMenuControllerImpl;
import startgamemenu.model.StartGameMenuModelImpl;
import startgamemenu.view.StartGameMenuViewImpl;
import startmenu.model.ModelController;

/**
 * menu secondario dove seleziono numero giocatori e rispettive razze.
 *
 */
public class StartGameMenu extends Application {

    /**{@inheritDoc}**/@Override
    public void start(final Stage stage) throws Exception {
        final StartGameMenuController menu = new StartGameMenuControllerImpl(new StartGameMenuViewImpl(stage),
                new StartGameMenuModelImpl(2));
        menu.showMenu();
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
