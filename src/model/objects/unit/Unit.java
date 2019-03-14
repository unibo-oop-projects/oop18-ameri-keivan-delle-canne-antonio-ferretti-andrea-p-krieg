package model.objects.unit;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

import model.objects.GameObject;
import model.objects.abilities.Ability;
import model.resources.Resource;

/**
 * unit's interface.
 */
public interface Unit extends GameObject {

    /**
     * @return unit's name.
     */
    String getName();

    /**
     * VEDERE SE TORNA UTILE!!!!!!!
     * 
     * set unit's strength.
     * 
     * @param strength is the amount of damage that the unit inflicts. void
     *                 setStrength(int strength);
     */

    /**
     * @return unit's strength.
     */
    int getStrength();

    /**
     * set unit's life.
     * 
     * @param hp is the unit's life.
     */
    void setHp(int hp);

    /**
     * get unit's life.
     * 
     * @return unit's life.
     */
    int getHp();

    /**
     * get initial life's value.
     * 
     * @return initialLife.
     */
    int getInitialHp();

    /**
     * if hp is equal to 0, the unit is dead.
     * 
     * @return true if it is dead
     */
    boolean isDead();

    /**
     * get unit's attack range.
     * 
     * @return unit's attack range.
     */
    int getAttackRange();

    /**
     * get unit's movement range.
     * 
     * @return unit's movement range.
     */
    int getMovementRange();

    /**
     * tell the unit it has moved and to reorganize it's internal state
     * consequently.
     */
    void move();

    /**
     * @return true if the number of movements in a turn is less than the number of
     *         possible movements.
     */
    boolean canMove();

    /**
     * tell the unit it has attacked and to reorganize it's internal state
     * consequently.
     */
    void attack();

    /**
     * @return true if the number of attacks in a turn is less than the number of
     *         possible attacks.
     */
    boolean canAttack();

    /**
     * @return if true, when the unit kills the opponent, he moves in the opponent's
     *         cell.
     */
    boolean movesAfterKill();

    /**
     * @param opponentsStrength damage inflicted by the opponent.
     */
    void takeDamage(int opponentsStrength);

    /**
     * resets the internal state of the unit as if it has never attacked or moved.
     * this method is called on the players units at the start of each player's
     * turn.
     */
    void reset();

    /**
     * @return the ability set of the unit
     */
    Set<Ability> getAbilities();

    /**
     * @param ability is an ability to add to ability set.
     */
    void addAbility(Ability ability);

    /**
     * @param ability is an ability to remove to ability set.
     */
    void removeAbility(Ability ability);

    /**
     * @return the cost of the unit.
     */
    Optional<Map<Resource, Integer>> getUnitCost();

    /**
     * 
     * @return unit's cost STRINGA.
     */
    String getUnitCostToString();

    /**
     * @return costo per sbloccare l'unità.
     * 
     */
    Optional<Map<Resource, Integer>> getUnlockUnitCost();

    /**
     * 
     * @return unit's cost STRINGA.
     */
    String getUnitUnlockCostToString();
}
