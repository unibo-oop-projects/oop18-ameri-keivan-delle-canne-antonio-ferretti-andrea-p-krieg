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
    
    String getActualSelectionName();
    
    int getNumberOfPossibleUnit();
    
    String getUnitName(int level);
    
    String getUnitCostToString(int level);

    boolean canCreate();

    boolean hasEnoughResourcesToCreate(int level);

    /**
     * @return la lista di unità creabile
     */
    List<Unit> getPossibleUnit();
}
