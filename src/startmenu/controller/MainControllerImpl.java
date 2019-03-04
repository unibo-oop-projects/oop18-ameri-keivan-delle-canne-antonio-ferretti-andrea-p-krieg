package startmenu.controller;

import startmenu.model.ModelController;
import startmenu.view.ViewController;

/**
 * Handles the interactions between the view and the model.
 */
public class MainControllerImpl implements MainController {

    private final ViewController view;
    private final ModelController model;

    /**
     * 
     * @param view  the view where it will get the input
     * 
     * @param model the model that handles the response on relatives actions
     */
    public MainControllerImpl(final ViewController view, final ModelController model) {
        this.model = model;
        this.view = view;
        this.view.setController(this);
    }

    @Override
    public void startGame() {
        this.model.callGameMenu();//this.view.getPrimaryStage());
    }

    @Override
    public void showMenu() {
        this.view.draw();
    }

}
