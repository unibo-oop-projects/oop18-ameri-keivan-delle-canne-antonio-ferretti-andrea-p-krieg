package model.objects;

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
    public static class Id extends GenericId<String> {

        public Id(final String id) {
            super(id);
        }
    }
    /**
     * @return the id
     */
    public Id getId();

}
