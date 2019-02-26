package model.map;

import java.util.Optional;
import java.util.Set;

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
     * @param from
     * @param to
     * @throws IllegalArgumentException
     */
    void moveUnit(Coordinates from, Coordinates to);

    /**
     * 
     * @param attackerCords
     * @param defenderCords
     * @return the coordinates of the attacker unit after the fight if still alive
     * @throws IllegalArgumentException if any of the passed coordinates doesn't
     *                                  have unit on them or the defender isn't the
     *                                  the attackers range
     */
    Optional<Coordinates> makeUnitFight(Coordinates attackerCords, Coordinates defenderCords);

    /**
     * 
     * @param from
     * @param to
     * @return the coordinates the unit can move to
     */
    Set<Coordinates> getUnitValidMovements(Coordinates unitCords);

    /**
     * 
     * @param from
     * @param to
     * @return the coordinates the unit can attack
     */
    Set<Coordinates> getUnitValidAttacks(Coordinates unitCords);

}
