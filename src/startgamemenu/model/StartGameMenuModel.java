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
     * 
     * @return true se i campi del giocatore sono tutti presenti.
     */
    boolean canBeAdded();

    /**
     * 
     * @return true se ci sono tutti i player.
     */
    boolean canStart(int currentPlayers);

    /**
     * Initiate a new game with the given players.
     */
    void startGame();

}
