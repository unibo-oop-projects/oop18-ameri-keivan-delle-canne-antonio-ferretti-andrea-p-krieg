package model.map;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import model.objects.unit.Unit;
import model.player.Player;
import model.player.skilltree.SkillTreeAttribute;
import util.Coordinates;

/**
 * this interface is used to play the game.
 * it allows the player to:
 * -create units
 * -move units around the map and make them interact with it
 * -pass the turn
 * -upgrade the skill-tree
 * 
 * it also allows to retriev information usefull to the game such as:
 * -player objective
 * -player resources
 * -actual state of the game map
 * -information about the objects on the game map
 */
public interface GameCommands extends ObservableGameMap {

    // ----------------------Action----------------------------------------

    /**
     * the unit on from moves on to, beware, after movement the unit can change
     * since the unit conquers any structure on it if present and steps on a vehicle
     * if a vehicle producer is there.
     * 
     * @param from actual unit position
     * @param to   destination
     * @throws IllegalArgumentException
     */
    void moveUnit(Coordinates from, Coordinates to);

    /**
     * 
     * @param attackerCords the attacker position
     * @param defenderCords the defender position
     * @return the coordinates of the attacker unit after the fight if still alive
     * @throws IllegalArgumentException if any of the passed coordinates doesn't
     *                                  have unit on them or the defender isn't the
     *                                  the attackers range
     */
    Optional<Coordinates> makeUnitFight(Coordinates attackerCords, Coordinates defenderCords);

    /**
     * @param unitCords the unit position
     * @return the coordinates the unit can move to
     */
    Set<Coordinates> getValidUnitMovements(Coordinates unitCords);

    /**
     * @param unitCords the unit position
     * @return the coordinates the unit can attack
     */
    Set<Coordinates> getValidUnitAttacks(Coordinates unitCords);

    // ------------------------------------Creation---------------------------------

    /**
     * AMERI.
     * 
     * @param cityPosition the position of the city to create the unit to
     * @param unit         to create
     * 
     * @throws IllegalArgumentException if canCreateUnitFromCity returns false
     */
    void createUnitFromCity(Unit unit, Coordinates cityPosition);

    /**
     * AMERI.
     * 
     * @param unit         to create
     * 
     * @param cityPosition the position of the city to create the unit to
     * 
     * @return true if is the turn of the player that own the selected things, if
     *         the selected thing is a structure that can create and if there isn't
     *         any unit over the structure.
     */
    boolean canCreateUnitFromCity(Unit unit, Coordinates cityPosition);

    /**
     * AMERI.
     * 
     * @return a list of all possible unit that a player can create
     */
    List<Unit> getPossibleUnit();

    // --------------------------------------------------------------------------------

    /**
     * AMERI. TODO rename skillTreeAttribute in skill.
     * 
     * @return a list of skill attributes.
     */
    List<SkillTreeAttribute> getSkillTreeUpgradableAttribute();

    /**
     * 
     * @param attributeToUpgrade
     * @return
     */
    boolean canUpgrade(SkillTreeAttribute attributeToUpgrade);

    /**
     * AMERI.
     * 
     * @param attribute to ugrade.
     * @throws IllegalArgumentException if canUpgrade returns false
     */
    void upgradeAttribute(SkillTreeAttribute attribute);

    /**
     * Initiate a new turn changing the current player.
     */
    void nextTurn();

    void endGame(Player winner);

    // ------------------------------------------------------------------------------

    Player getCurrentPlayer();

    String getPlayerInfo();

}
