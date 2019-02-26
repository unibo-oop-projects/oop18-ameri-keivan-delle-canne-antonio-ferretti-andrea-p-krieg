package startgamemenu.model;

import java.util.LinkedList;
import java.util.List;

import model.player.Player;

public class StartGameMenuModelImpl implements StartGameMenuModel {

    private int numberOfPlayers;
    private final List<Player> players;

    public StartGameMenuModelImpl(final int numberOfPlayers) {
        this.numberOfPlayers = numberOfPlayers;
        players = new LinkedList<>();
    }

    @Override
    public int getPlayerNumber() {
        return this.numberOfPlayers;
    }

    @Override
    public List<Player> getPlayers() {
        return this.players;
    }

}
