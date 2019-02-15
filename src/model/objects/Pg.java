package model.objects;

import util.Coordinates;

/**
 * the starting point for every pg 
 *///TODO keivan
public interface Pg extends GameObject {
	
	boolean isInAttackRange(int distance);
	
	boolean isInMovementRange(int distance);
	
	void takeDamage(int damage);
	
	int getAttack();
	
	boolean isDead();

	boolean moveOnKill();
	
}
