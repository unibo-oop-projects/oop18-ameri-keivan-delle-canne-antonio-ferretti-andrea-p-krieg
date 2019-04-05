package model;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import controller.selection.Selection;
import model.objects.GameObject;
import model.objects.structures.Structure;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import model.player.Player;
import model.player.skilltree.SkillTreeAttribute;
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

    Optional<Structure> getStructure(Coordinates cords);

    Terrain getTerrain(Coordinates cords);

    /**
     * @param cords .
     * @return the selection of the case
     */
    Optional<Selection> getCaseSelection(Coordinates cords);

    int getMapSize();

    /**
     * 
     * @return the actually selected entity if any TODO add coordinates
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
     * AMERI.
     * 
     * @return se può creare l'unità.
     */
    boolean canCreate();

    /**
     * AMERI. TODO farlo interno a can create.
     * 
     * @param cost costo della cosa da creare.
     * @return true se si può creare.
     */
    boolean hasEnoughResources(Cost cost);

    /**
     * AMERI. TODO rename skillTreeAttribute in skill.
     * 
     * @return a list of skill attributes.
     */
    List<SkillTreeAttribute> getSkillTreeAttribute();

    /**
     * AMERI. TODO togliere, ricavabile dalla lista
     * 
     * @return size of list of skill attributes.
     */
    int getSkillTreeAttributeSize();

    /**
     * AMERI.
     * 
     * @param attribute to ugrade.
     */
    void upgradeAttribute(SkillTreeAttribute attribute);

    void endGame(Player winner);

    Player getCurrentPlayer();

    String getPlayerInfo();

    Set<Coordinates> getValidUnitMovements(Coordinates unitPosition);

    Set<Coordinates> getValidUnitAttacks(Coordinates unitPosition);

    void moveUnit(Coordinates from, Coordinates to);

    Optional<Coordinates> makeUnitFight(Coordinates attackerPosition, Coordinates defenderPosition);

    Map<Coordinates, List<GameObject>> getMapState();

}
