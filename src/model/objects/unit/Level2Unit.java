package model.objects.unit;

import java.util.Optional;

import model.player.Player;

/**
 * level two unit is an mid distance soldier, like archer.
 */
public class Level2Unit extends UnitImpl {

    private static final int STRENGTH = 10;
    private static final int HP = 15;
    private static final int MOV_RANGE = 1;
    private static final int ATT_RANGE = 3;
    private static final int POSSIBLE_MOV = 1;
    private static final int POSSIBLE_ATT = 1;

    /**
     * class's constructor.
     * 
     * @param owner is the unit's owner.
     * @param name  is unit's name.
     */
    public Level2Unit(final Player owner, final String name) {
        super(Optional.of(owner), name, STRENGTH + owner.getRace().getAttRangeBoost(UnitType.midDistance),
                HP + owner.getRace().getHpBoost(UnitType.midDistance),
                MOV_RANGE + owner.getRace().getMovRangeBoost(UnitType.midDistance),
                ATT_RANGE + owner.getRace().getAttRangeBoost(UnitType.midDistance),
                POSSIBLE_MOV + owner.getRace().getPossibleMovBoost(UnitType.midDistance),
                POSSIBLE_ATT + owner.getRace().getPossibleAttBoost(UnitType.midDistance), true);
    }

    /**
     * PROVA UNITA'. ELIMINALO.
     * 
     * @param name nome.
     */
    public Level2Unit(final String name) {
        super(Optional.empty(), name, STRENGTH, HP, MOV_RANGE, ATT_RANGE, POSSIBLE_MOV, POSSIBLE_ATT, true);
    }

}
