package startmenu.model;

import java.util.List;

import javafx.stage.Stage;
import model.GameRules;

/**
 * The model that handles the action on relative communications from the
 * controller.
 */
public interface ModelController {

    /**
     * When called has to give the control to the second menu.
     */
    void callGameMenu();// Stage stage);

    /**
     * @return the possible GameRules to be chosen
     */
    List<GameRules> getGameMode();
}
