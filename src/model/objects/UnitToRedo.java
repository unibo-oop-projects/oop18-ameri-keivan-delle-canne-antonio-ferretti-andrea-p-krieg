package model.objects;

import model.objects.GameObject;

//TODO adapt to the original unit, methods in there are needed
public interface UnitToRedo extends GameObject{

	/**
	 *
	 * @return unit's name.
	 */
	 String getName();
	
	 /**VEDERE SE TORNA UTILE!!!!!!!
	  * 
	 * set unit's strength.
	 * 
	 * @param strength is the amount of damage that the unit inflicts.
	 */
	//void setStrength(int strength);

	/**
	 * 
	 * @return unit's strength.
	 */
	int getStrength();

	/**
	 * set unit's life.
	 * 
	 * @param life is the unit's life.
	 */
	void setLife(int life);

	/**
	 * get unit's life.
	 * 
	 * @return unit's life.
	 */
	int getLife();
	
	/**
	 * get initial life's value.
	 * 
	 * @return initialLife.
	 */
	int getInitialLife();
	
	/**
	 * if life is equal to 0, the unit is dead.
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

	void setMovement(boolean isMoved);

	boolean isMoved();

	void setAttack(boolean hasAttacked);

	boolean hasAttacked();

	boolean moveOnKill();
	
	void takeDamage(int opponentsStrength);

}
