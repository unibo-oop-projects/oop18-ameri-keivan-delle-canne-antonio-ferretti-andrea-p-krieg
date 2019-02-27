package startmenu.model;

import javafx.stage.Stage;
import view.objects.ImageFactoryWithCache;

/**
 * Handles the communications by the controller.
 */
public class ModelControllerImpl implements ModelController {

    // private final SecondMenu secondMenu;

    @Override
    public void callSecondMenu(final Stage stage) {
        // secondMenu.start();
        final controller.MainController game = new controller.MainControllerImpl(new view.ViewControllerImpl(stage, new ImageFactoryWithCache()), new model.ModelControllerImpl());
        game.startGame();
    }

}
