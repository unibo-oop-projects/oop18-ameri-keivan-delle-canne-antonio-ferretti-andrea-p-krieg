package controller;

import model.player.Player;
import view.OverlayView;

public class OverlayViewControllerImpl implements OverlayViewController {

    private final OverlayView view;
    private String textToBeShowed;

    public OverlayViewControllerImpl(final OverlayView view) {
        this.view = view;
    }
    
    @Override
    public String getText() {
        return this.textToBeShowed;
    }

    @Override
    public void callEndGameDialog(final Player player) {
        this.textToBeShowed = "CONGRATULATIONS\nPlayer " + player.getName() + " won!";
        this.view.endGameDialog();
    }

}
