package model;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import model.objects.GameObject;
import model.objects.structures.OwnableStructure;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import model.objects.unit.vehicle.Vehicle;
import model.player.Player;
import model.player.skilltree.SkillTreeAttribute;
import model.resources.Resource;
import model.selection.Selection;
import util.Coordinates;

/**
 * Used by the main controller to get information about the map status and to
 * give model commands. questa classe è quella della mappa, il nome per ora è
 * questo perche è l'unica cosa che comunica con il controller, però quando
 * facciamo il model controller vero e proprio(quello che unisce player, turni,
 * regole la roba che è qui dentro si sposta in un altra classe.
 */
public interface ModelController {

    /**
     * tells the model a cell has been selected and to arragne itself in funciton of
     * it.
     * 
     * @param cords
     */
    void selectCell(Coordinates cords);

    /**
     * used by the controller to draw the view.
     * 
     * @param cords
     */
    Optional<Unit> getUnit(Coordinates cords);

    Optional<OwnableStructure> getStructure(Coordinates cords);

    Terrain getTerrain(Coordinates cords);

    /**
     * @param cords .
     * @return the selection of the case
     */
    Optional<Selection> getCaseSelection(Coordinates cords);

    int getMapSize();

    /**
     * 
     * @return the actually selected entity if any
     * TODO add coordinates
     */
    Optional<GameObject> getActualSelection();

    /**
     * Initiate a new turn changing the current player.
     */
    void nextTurn();

    /**
     * AMERI.
     * 
     * @return a list of all possible unit that a player can create
     */
    List<Unit> getPossibleUnit();

    /**
     * AMERI.
     * 
     * @param unitLevel to create
     */
    void createUnitFromSelectedCity(int unitLevel);

    /**
     * TODO: AMERI.
     * 
     * @return true if is the turn of the player that own the selected things, 
     * if the selected thing is a structure that can create and if there isn't any 
     * unit over the structure.
     */
    boolean canCreate();

    /**
     * AMERI.
     * 
     * @param cost costo della cosa da creare.
     * @return true se si può creare.
     */
    boolean hasEnoughResources(Cost cost);

    /**
     * AMERI.
     * 
     * @return a list of skill attributes.
     */
    List<SkillTreeAttribute> getSkillTreeUpgradableAttribute();

    /**
     * AMERI.
     * 
     * @return size of list of skill attributes.
     */
    int getSkillTreeUpgradableAttributeSize();

    /**
     * AMERI.
     * 
     * @param attribute to ugrade.
     */
    void upgradeAttribute(SkillTreeAttribute attribute);

    void endGame(Player winner);

    Player getCurrentPlayer();
    
    String getPlayerInfo();

}
