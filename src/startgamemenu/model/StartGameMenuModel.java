package startgamemenu.model;

import java.util.List;
import model.player.Player;

/**
 * interfaccia model.
 */
public interface StartGameMenuModel {

    /**
     * 
     * @return il numero di giocatori
     */
    int getPlayerNumber();

    /**
     * 
     * @param currentPlayers numero attuale di giocatori.
     */
    void setCurrentPlayers(int currentPlayers);

    int getMinimumPlayers();

    int getMaximumPlayers();

    /**
     * 
     * @return la lista di giocatori
     */
    List<Player> getPlayers();

    /**
     * 
     * @return la lista dei nomi delle razze
     */
    List<String> getRaceNameList();

    /**
     * se può essere aggiunto lo aggiungo.
<<<<<<< HEAD
<<<<<<< HEAD
     * 
     * @param name     .
=======
     * @param id.
     * @param name .
>>>>>>> 439479b92dce90b63efc9e376f6ecade4015cf85
=======
     * 
     * @param id       .
     * @param name     .
>>>>>>> 21e7eef65f3d56f9e2e42d6918bc4305328c256e
     * @param raceName .
     * @return true se è stato aggiunto.
     */
    boolean canAddThePlayer(int id, String name, String raceName);

    /**
     * Initiate a new game with the given players.
     */
    void startGame();
    
    /**
     * 
     * @return true se ci sono tutti i player.
     */
    boolean canStart();

}
