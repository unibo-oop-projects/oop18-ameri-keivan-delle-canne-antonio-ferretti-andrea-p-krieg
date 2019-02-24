package model;

/**
 * describes the selection in a case of the game map.
 */
public enum Selection {
    /** the unit on this case is selected. */
    UNIT,
    /** the terrain on this case is selected. */
    TERRAIN,
    /** the structure on this case is selected. */
    STRUCTURE,
    /** if the case is selected the actually selected unit will move on it. */
    MOVEMENT,
    /** if the case is selected the actually selected unit will attack the unit on it. */
    ATTACK;
}
