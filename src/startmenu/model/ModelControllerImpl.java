package startmenu.model;

<<<<<<< HEAD
import application.StartGameMenu;
import javafx.stage.Stage;
=======
import javafx.stage.Stage;
import view.objects.ImageFactoryWithCache;
>>>>>>> d49deef3503135aa566acc50b29f3e471f5d5891

/**
 * Handles the communications by the controller.
 */
public class ModelControllerImpl implements ModelController {

    private final StartGameMenu gameMenu;

    public ModelControllerImpl() {
        this.gameMenu = new StartGameMenu();
    }

    @Override
<<<<<<< HEAD
    public void callGameMenu() {
        try {
            gameMenu.start(new Stage());
        } catch (Exception e) {
            e.printStackTrace();
        };
=======
    public void callSecondMenu(final Stage stage) {
        // secondMenu.start();
        final controller.MainController game = new controller.MainControllerImpl(new view.ViewControllerImpl(stage, new ImageFactoryWithCache()), new model.ModelControllerImpl());
        game.startGame();
>>>>>>> d49deef3503135aa566acc50b29f3e471f5d5891
    }

}
