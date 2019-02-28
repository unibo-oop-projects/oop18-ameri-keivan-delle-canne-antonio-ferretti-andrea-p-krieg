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
<<<<<<< HEAD
        this.model.callGameMenu();
=======
        this.model.callSecondMenu(this.view.getPrimaryStage());
>>>>>>> d49deef3503135aa566acc50b29f3e471f5d5891
    }

    @Override
    public void showMenu() {
        this.view.draw();
    }

}
