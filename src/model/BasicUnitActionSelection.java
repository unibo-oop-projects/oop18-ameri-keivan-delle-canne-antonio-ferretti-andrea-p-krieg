package model;

/**
 * describes the selection in a case of the game map.
 */
public enum BasicUnitActionSelection implements Selection {
	/** if the case is selected the actually selected unit will move on it. */
	MOVEMENT,
	/**
	 * if the case is selected the actually selected unit will attack the unit on
	 * it.
	 */
	ATTACK;

	@Override
	public String getId() {
		return this.toString().toLowerCase();
	}
}
