package model;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import javafx.util.Pair;
import model.objects.GameObject;
import model.objects.structures.Structure;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import model.player.Player;
import model.player.skilltree.SkillTreeAttribute;
import util.Coordinates;

/**
 * TODO funzionalità fornite, come usare, vincoli
 * 
 * Used by the main controller to get information about the map status and to
 * give model commands. questa classe è quella della mappa, il nome per ora è
 * questo perche è l'unica cosa che comunica con il controller, però quando
 * facciamo il model controller vero e proprio(quello che unisce player, turni,
 * regole la roba che è qui dentro si sposta in un altra classe.
 */
public interface ModelController {

    /**
     * used by the controller to draw the view.
     * 
     * @param cords
     */
    Optional<Unit> getUnit(Coordinates cords);

    Optional<Structure> getStructure(Coordinates cords);

    Terrain getTerrain(Coordinates cords);

    Map<Coordinates, List<GameObject>> getMapState();

    /**
     * 
     * @return Pair<width, height>
     */
    Pair<Integer, Integer> getMapSize();

    // ------------------------------------------------------------------------------

    Set<Coordinates> getValidUnitMovements(Coordinates unitPosition);

    Set<Coordinates> getValidUnitAttacks(Coordinates unitPosition);

    void moveUnit(Coordinates from, Coordinates to);

    Optional<Coordinates> makeUnitFight(Coordinates attackerPosition, Coordinates defenderPosition);
    // ------------------------------------------------------------------------------

    /**
     * AMERI.
     * 
     * @return a list of all possible unit that a player can create
     */
    List<Unit> getPossibleUnit();

    /**
     * AMERI.
     * 
     * @param cityPosition the position of the city to create the unit to
     * @param unitLevel    to create
     * 
     * @throws IllegalArgumentException if canCreateUnitFromCity returns false
     */
    void createUnitFromCity(int unitLevel, Coordinates cityPosition);

    /**
     * AMERI.
     * 
     * @param unitLevel    to create
     * 
     * @param cityPosition the position of the city to create the unit to
     * 
     * @return true if is the turn of the player that own the selected things, if
     *         the selected thing is a structure that can create and if there isn't
     *         any unit over the structure.
     */
    boolean canCreateUnitFromCity(int unitLevel, Coordinates cityPosition);

    /**
     * AMERI. TODO farlo interno a can create.
     * 
     * @param cost costo della cosa da creare.
     * @return true se si può creare.
     */
    // boolean hasEnoughResources(Cost cost);

    // ------------------------------------------------------------------------------

    /**
     * AMERI. TODO rename skillTreeAttribute in skill.
     * 
     * @return a list of skill attributes.
     */
    List<SkillTreeAttribute> getSkillTreeUpgradableAttribute();

    /**
     * 
     * @param attrbuteToUpgrade
     * @return
     */
    boolean canUpgrade(SkillTreeAttribute attrbuteToUpgrade);

    /**
     * AMERI.
     * 
     * @param attribute to ugrade.
     * @throws IllegalArgumentException if canUpgrade returns false
     */
    void upgradeAttribute(SkillTreeAttribute attribute);

    // ------------------------------------------------------------------------------

    /**
     * Initiate a new turn changing the current player.
     */
    void nextTurn();

    void endGame(Player winner);

    // ------------------------------------------------------------------------------

    Player getCurrentPlayer();

    String getPlayerInfo();

}
