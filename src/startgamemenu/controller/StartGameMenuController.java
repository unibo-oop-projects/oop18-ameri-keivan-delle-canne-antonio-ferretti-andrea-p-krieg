package startgamemenu.controller;

public interface StartGameMenuController {

    /**
     * Shows the menu.
     */
    void showMenu();

    /**
     * start game.
     */
    void startGame();

    int getInitialPlayers();

    int getMinimumPlayers();

    int getMaximumPlayers();

    int getCurrentPlayers();

    void setCurrentPlayers(int currentPlayers);
    
    boolean setEnable();
}
