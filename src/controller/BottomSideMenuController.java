package controller;

import java.util.List;
import java.util.Optional;

import model.objects.GameObject;
import model.objects.unit.Unit;

/**
 * AMERI side bottom menu interface.
 *
 */
public interface BottomSideMenuController extends SecondaryController {

    /**
     * metodo legato alla crezione di un'unità.
     * 
     * @param unitLevel to create.
     */
    void createUnit(int unitLevel);

    /**
     * metodo legato all'aggiornamento del menù.
     */
    void update();

    /**
     * @return l'oggetto attualmente selezionato.
     */
    Optional<GameObject> getActualSelection();

    /**
     * @return true se la cosa selezionata è complessa e se è del giocatore attuale
     *         e che non ci sia già un altra unità sopra.
     */
    boolean canCreate();

    /**
     * @param unit to create.
     * @return true if you can create the unit.
     */
    boolean hasEnoughResourcesToCreate(Unit unit);

    /**
     * @return la lista di unità creabile
     */
    List<Unit> getPossibleUnit();
}
