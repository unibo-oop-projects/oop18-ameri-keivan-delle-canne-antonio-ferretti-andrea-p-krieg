package startgamemenu.view;

import startgamemenu.controller.StartGameMenuController;
import startmenu.controller.MainController;

/**
 * interfaccia view.
 */
public interface StartGameMenuView {
    /**
     * 
     * @param controller the controller of the view
     */
    void setController(StartGameMenuController controller);

    /**
     * Draws the GUI and refresh it depending on the button selected.
     */
    void draw();

    /**
     * When clicked new game has to communicate it to the controller.
     */
    void newGame();
}
