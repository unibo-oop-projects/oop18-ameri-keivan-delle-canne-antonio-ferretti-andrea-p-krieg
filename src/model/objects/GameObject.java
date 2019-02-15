package model.objects;

import java.util.Optional;

import model.player.Player;
import util.GenericId;

/**
 * interfaccia funzionale, usato per interfacciarsi con controller, tramite l'id
 * vengono identificati i vari oggetti del gioco può contenerre altre info utili
 * per itnerfacciarsi in futuro.
 */
public interface GameObject {
    /**
     * Identifier for a game object.
     */
    static class Id extends GenericId<String> {

        Id(final String id) {
            super(id);
        }
    }

    //Optional<Player> getPlayerOwner();//TODO ferro

    //void setPlayerOwner();
    /**
     * @return the id
     */
    Id getId();

}
