package gameselectionmenu.model;

import java.util.List;
import model.player.Player;

/**
 * interfaccia model.
 */
public interface SelectionMenuModel {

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
     * 
     * @param name     .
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
