package view;

/**
 * describes the selection in a case of the game map.
 */
public enum Selection {
    /** the pg on this case is selected. */
    PG,
    /** the terrain on this case is selected. */
    TERRAIN,
    /** the structure on this case is selected. */
    STRUCTURE,
    /** if the case is selected the actually selected pg will move on it. */
    MOVEMENT,
    /** if the case is selected the actually selected pg attack the pg on it. */
    ATTACK;
}
