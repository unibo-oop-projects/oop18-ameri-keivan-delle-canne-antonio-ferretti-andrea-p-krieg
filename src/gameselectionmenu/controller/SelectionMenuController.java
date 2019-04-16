package gameselectionmenu.controller;

import java.util.List;

public interface SelectionMenuController {

    /**
     * Shows the menu.
     */
    void showMenu();

    /**
     * start game.
     */
    void startGame(double height, double width);

    int getMinimumPlayers();

    int getMaximumPlayers();

    int getCurrentPlayers();

    void setCurrentPlayers(int currentPlayers);

    /**
     * controllo uno per uno se le info del giocatore sono giuste. chiama il
     * controllo al model dopo aver verificato che entrambi ci siano.
     * 
     * @param name     nome del player.
     * @param raceName nome della razza.
     * @return true se sono presenti entrambi
     */
    boolean verify(int id, String name, String raceName);

    /**
     * 
     * @return true se i giocatori inseriti sono uguali a quelli in lista
     */
    boolean canStartGame();

    List<String> getRaceNameList();
}
