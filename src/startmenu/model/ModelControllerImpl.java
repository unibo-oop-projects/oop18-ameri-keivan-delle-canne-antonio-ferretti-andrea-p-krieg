package startmenu.model;

import application.StartGameMenu;
import javafx.stage.Stage;

/**
 * Handles the communications by the controller.
 */
public class ModelControllerImpl implements ModelController {

    private final StartGameMenu gameMenu;

    /**
     * Initiate the model.
     */
    public ModelControllerImpl() {
        this.gameMenu = new StartGameMenu();
    }

    /**{@inheritDoc}**/@Override
    public void callGameMenu() {
        try {
            gameMenu.start(new Stage());
        } catch (Exception e) {
            e.printStackTrace();
        };
    }

}
