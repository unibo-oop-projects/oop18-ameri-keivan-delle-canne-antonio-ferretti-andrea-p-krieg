package controller;

import model.player.Player;

public interface OverlayViewController {

    void callEndGameDialog(Player player);
    
    String getText();
}
