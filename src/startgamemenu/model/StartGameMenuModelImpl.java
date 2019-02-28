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

    @Override
    public void addPlayers(final Player player) {
        this.players.add(player);
    }

    @Override
    public boolean canBeAdded() {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean canStart() {
        // TODO Auto-generated method stub
        return false;
    }

}
