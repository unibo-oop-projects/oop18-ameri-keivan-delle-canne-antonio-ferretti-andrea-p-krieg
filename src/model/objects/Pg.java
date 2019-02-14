package model.objects;

import util.Coordinates;

public interface Pg extends GameObject {
	
	boolean isInAttackRange(int distance);
	
	boolean isInMovementRange(int distance);
	
	void takeDamage(int damage);
	
	int getAttack();
	
	boolean isDead();

	boolean moveOnKill();
	
}
