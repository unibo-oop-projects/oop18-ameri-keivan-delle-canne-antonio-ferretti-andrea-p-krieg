package sidemenu.bottom;

import java.util.List;
import java.util.Optional;

import controller.MainController;
import controller.SecondaryController;
import model.objects.GameObject;
import model.objects.unit.Unit;

/**
 * AMERI gameMap side menu.
 * FARE UN INTERFACCIA COMUNE PER TOP E BOTTOM CON addObserver e notifyObserver
 *
 */
public interface BottomSideMenuController extends SecondaryController {

    public void createUnit(final int unitLevel);

    public void update();

    /**
     * @param obs the observer for this controller
     */
    void addObserver(MainController obs);

    /**
     * Notifies the observer.
     */
    void notifyObserver();
    
    Optional<GameObject> getActualSelection();
}
