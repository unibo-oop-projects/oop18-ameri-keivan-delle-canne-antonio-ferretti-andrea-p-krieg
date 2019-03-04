package startmenu.model;

import application.StartGameMenu;
import javafx.stage.Stage;
import view.objects.ImageFactoryWithCache;

/**
 * Handles the communications by the controller.
 */
public class ModelControllerImpl implements ModelController {

    private final StartGameMenu gameMenu;

    public ModelControllerImpl() {
        this.gameMenu = new StartGameMenu();
    }

    @Override
    public void callGameMenu() {
        try {
            gameMenu.start(new Stage());
        } catch (Exception e) {
            e.printStackTrace();
        };
    }

        public void callSecondMenu(final Stage stage) {
        // secondMenu.start();
        final controller.MainController game = new controller.MainControllerImpl(new view.ViewControllerImpl(stage, new ImageFactoryWithCache()), new model.ModelControllerImpl());
        game.startGame();
    }

}
