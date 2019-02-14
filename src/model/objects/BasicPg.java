package model.objects;

import model.objects.GameObject.Id;

public class BasicPg implements Pg {
	
	private static final GameObject.Id id = new Id("soldier_t");

	@Override
	public boolean isInAttackRange(int distance) {
		return isInMovementRange(distance);
	}
	
	public BasicPg() {
	}

	@Override
	public boolean isInMovementRange(int distance) {
		return true;
	}

	@Override
	public GameObject.Id getId() {
		return id;
	}

	@Override
	public void takeDamage(int damage) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int getAttack() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public boolean isDead() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean moveOnKill() {
		// TODO Auto-generated method stub
		return true;
	}

}
