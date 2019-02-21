package model.objects.unit;

import java.util.Set;

import model.objects.Ability;
import model.objects.GameObject;

/**
 * the starting point for every unit.
 */
public interface Unit extends GameObject {

    /**
     * a unit can attack multiple times, after a unit has moved it can attack.
     * 
     * @return whether the unit can attack
     */
    boolean canAttack();

    /**
     * a unit can only move once, after a unit has attacked it can't move.
     * 
     * @return whether the unit can move
     */
    boolean canMove();

    /**
     * 
     * @return the attack range of the unit
     */
    int getAttackRange();

    /**
     * 
     * @return the movement range of the unit
     */
    int getMovementRange();

    /**
     * tell the unit it has moved and to reorganize it's internal state
     * consequently.
     */
    void move();

    /**
     * tell the unit it has attacked and to reorganize it's internal state
     * consequently.
     */
    void attack();

    /**
     * resets the internal state of the unit as if it has never attacked or moved.
     * this method is called on the players units at the start of each player's
     * turn.
     */
    void reset();

    void takeDamage(int damage);
    
    boolean isDead();
    
    boolean moveOnKill();

    /**
     * 
     * @return the attack status of the unit
     */
    int getAttack();

    /**
     * 
     * @return the actual hp of the unit
     */
    int getHp();

    /**
     * 
     * @return the ability set of the unit
     */
    Set<Ability> getAbilities();
    // none of the previous method can be removed because all needed, only others
    // can be added

    // the following are used for example in power ups, maybe add ability and remove
    // ability can be removed if abilities in units are permanent

    void addAbility(Ability ability);

    void removeAbility(Ability ability);


}
