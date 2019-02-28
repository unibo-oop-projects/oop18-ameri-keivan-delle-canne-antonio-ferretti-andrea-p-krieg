package startgamemenu.model;

import java.util.List;

import model.player.Player;

public interface StartGameMenuModel {

    int getPlayerNumber();
    
    List<Player> getPlayers();

    void addPlayers(Player player);
    
    boolean canBeAdded();
    
    boolean canStart();
}