package controller;

import java.util.Map;

import model.ModelController;
import model.resources.Resource;
import view.UpdatableView;

/**
 * The controller of the top side of the side menu.
 */
public class TopSideMenuController extends SecondaryControllerImpl {

    private final ModelController gameModel;

    /**
     * @param view  the view related to this controller
     * 
     * @param model the model of the game
     */
    public TopSideMenuController(final UpdatableView view, final ModelController model) {
        super(view);
        this.gameModel = model;
    }

    /**
     * @return the map of the resources and their quantities of the current turn player
     */
    public Map<Resource, Integer> getResourceInfo() {
        return this.gameModel.getCurrentPlayer().getResourceMap();
    }

    /**
     * @return the name of the current turn player
     */
    public String getPlayerName() {
        return this.gameModel.getCurrentPlayer().getName();
    }
    
    /**{@inheritDoc}**/@Override
    public void notifyObserver() {
        this.gameModel.nextTurn();
        super.notifyObserver();
    }
}
