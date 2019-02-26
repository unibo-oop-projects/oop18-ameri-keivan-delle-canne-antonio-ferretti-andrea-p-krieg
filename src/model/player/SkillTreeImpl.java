package model.player;
 
public class SkillTreeImpl implements SkillTree {

    private static final int INITIAL_UNIT_LEVEL = 1;

    private int unitLevel;

    public SkillTreeImpl() {
        this.unitLevel = INITIAL_UNIT_LEVEL;
    }

    @Override
    public boolean canIncreaseUnitLevel(final int gold, final int wood) {
        return false;
    }

    @Override
    public void increaseUnitLevel() {
        this.unitLevel++;
    }

}
