package sidemenu.bottom;

import java.util.List;
import java.util.Optional;

import controller.MainController;
import controller.SecondaryController;
import model.objects.GameObject;
import model.objects.unit.Unit;

/**
 * AMERI gameMap side menu. FARE UN INTERFACCIA COMUNE PER TOP E BOTTOM CON
 * addObserver e notifyObserver
 *
 */
public interface BottomSideMenuController extends SecondaryController {

    public void createUnit(final int unitLevel);

    public void update();

    Optional<GameObject> getActualSelection();

    /**
     * 
     * @return true se la cosa selezionata è complessa e se è del giocatore attuale
     *         e che non ci sia già un altra unità sopra.
     */
    boolean canCreate();

    /**
     * 
     * @param unit to create.
     * @return true if you can create the unit.
     */
    boolean hasEnoughResourcesToCreate(Unit unit);

    /**
     * 
     * @return la lista di unità creabile
     */
    List<Unit> getPossibleUnit();
}
