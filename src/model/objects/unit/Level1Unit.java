package model.objects.unit;

import java.util.Optional;

import model.player.Player;

/**
 * level one unit is a basic soldier.
 */
public class Level1Unit extends UnitImpl {

    private static final int STRENGTH = 20;
    private static final int HP = 20;
    private static final int MOV_RANGE = 1;
    private static final int ATT_RANGE = 1;
    private static final int POSSIBLE_MOV = 1;
    private static final int POSSIBLE_ATT = 1;

    private final UnitType unitType = UnitType.lowDistanceBasic;

    /**
     * class's constructor.
     * 
     * @param owner is the unit's owner.
     * @param name  is unit's name.
     */
    public Level1Unit(final Player owner, final String name) {
        super(Optional.of(owner), name, STRENGTH + owner.getRace().getAttRangeBoost(UnitType.lowDistanceBasic),
                HP + owner.getRace().getHpBoost(UnitType.lowDistanceBasic),
                MOV_RANGE + owner.getRace().getMovRangeBoost(UnitType.lowDistanceBasic),
                ATT_RANGE + owner.getRace().getAttRangeBoost(UnitType.lowDistanceBasic),
                POSSIBLE_MOV + owner.getRace().getPossibleMovBoost(UnitType.lowDistanceBasic),
                POSSIBLE_ATT + owner.getRace().getPossibleAttBoost(UnitType.lowDistanceBasic), true);
    }

    /**
     * PROVA UNITA'. ELIMINALO.
     * 
     * @param name nome.
     */
    public Level1Unit(final String name) {
        super(Optional.empty(), name, STRENGTH, HP, MOV_RANGE, ATT_RANGE, POSSIBLE_MOV, POSSIBLE_ATT, true);
    }

}
