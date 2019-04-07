package newmodel;

import controller.selection.SelectionController;
import model.SkillTreeCommands;
import model.TurnManagementCommands;
import model.map.ObservableGameMap;
import model.objects.unit.Unit;

/**
 * maschera i comandi di game commands con la selezione.
 */
public interface GameCommandsUsingSelection
        extends SelectionController, ObservableGameMap, SkillTreeCommands, TurnManagementCommands {

    /**
     * AMERI.
     * 
     * @param unit to create
     * 
     * @throws IllegalArgumentException if canCreateUnitFromCity returns false
     */
    void createUnitFromSelectedCity(Unit unit);

    /**
     * AMERI.
     * 
     * @param unit to create
     * 
     * 
     * @return true if a method that creates a unit can be called
     */
    boolean canCreateUnit(Unit unit);

}
