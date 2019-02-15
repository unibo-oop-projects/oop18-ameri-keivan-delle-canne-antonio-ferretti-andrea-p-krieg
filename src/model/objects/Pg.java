package model.objects;

import util.Coordinates;

// TODO keivan
/**
 * the starting point for every pg.
 */
public interface Pg extends GameObject {

    /**
     * a unit can attack multiple times, after a unit has moved it can attack.
     * 
     * @param distance the distance of the unit to be attacked
     * @return whether the unit in the passed distance can be attacked
     */
    boolean canAttack(int distance);

    /**
     * a unit can only move once, after a unit has attacked it can't move.
     * 
     * @param distance the distance of the case to move
     * @return whether the unit can move in the case of the passed distance
     */
    boolean canMove(int distance);

    void move();

    void attack();

    void reset();

    boolean canAct();

    void takeDamage(int damage);

    int getAttack();

    boolean isDead();

    boolean moveOnKill();

}
