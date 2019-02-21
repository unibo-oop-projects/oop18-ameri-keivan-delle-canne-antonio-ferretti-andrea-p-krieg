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
     * @return whether the unit in the passed distance can be attacked
     */
    boolean canAttack();

    /**
     * a unit can only move once, after a unit has attacked it can't move.
     * 
     * @return whether the unit can move in the case of the passed distance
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

    void move();

    void attack();

    void reset();

    boolean canAct();

    void takeDamage(int damage);

    int getAttack();

    int getHp();

    boolean isDead();

    boolean moveOnKill();

    Set<Ability> getAbilities();

    void addAbility(Ability ability);

    void removeAbility(Ability ability);

}
