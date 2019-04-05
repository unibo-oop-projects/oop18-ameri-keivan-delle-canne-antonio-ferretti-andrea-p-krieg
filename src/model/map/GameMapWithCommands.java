package model.map;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import model.objects.GameObject;
import util.Coordinates;

/**
 * a game map with commands, used to handle movement and attack.
 */
public interface GameMapWithCommands extends GameMap {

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

}
