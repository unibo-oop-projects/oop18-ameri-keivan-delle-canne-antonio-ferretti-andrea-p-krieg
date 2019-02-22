package model;

/**
 * describes the selection in a case of the game map.
 */
public enum Selection {
    /** the unit on this case is selected. */
    PG,
    /** the terrain on this case is selected. */
    TERRAIN,
    /** if the case is selected the actually selected unit will move on it. */
    MOVEMENT,
    /** if the case is selected the actually selected unit attack the pg on it. */
    ATTACK;
}
