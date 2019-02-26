package startgamemenu.controller;

import startgamemenu.model.StartGameMenuModel;
import startgamemenu.view.StartGameMenuView;
import startmenu.model.ModelController;
import startmenu.view.ViewController;

/**
 * controller del menu che appare prima di iniziare la partita.
 */
public class StartGameMenuControllerImpl implements StartGameMenuController {

    private static final int INITIAL_PLAYERS = 2;

    private final StartGameMenuView view;
    private final StartGameMenuModel model;

    /**
     * 
     * @param view  the view where it will get the input
     * 
     * @param model the model that handles the response on relatives actions
     */
    public StartGameMenuControllerImpl(final StartGameMenuView view, final StartGameMenuModel model) {
        this.model = model;
        this.view = view;
        this.view.setController(this);
    }

    @Override
    public void showMenu() {
        this.view.draw();
    }

    @Override
    public void startGame() {
    }

}
