package model.player.skilltree;

import model.Cost;

/**
 * classe astratta.
 *
 */
public abstract class SkillTreeAttributeAbstract implements SkillTreeAttribute {

    protected int currentValue;

    /**
     * constructor.
     * 
     * @param currentLevel .
     */
    public SkillTreeAttributeAbstract(final int currentLevel) {
        this.currentValue = currentLevel;
    }

    /** {@inheritDoc} **/
    @Override
    public void upgrade() {
        verify();
        this.currentValue++;
    }

    /** {@inheritDoc} **/
    @Override
    public String getCostToString() {
        return getCost().toString();
    }

    /** {@inheritDoc} **/
    @Override
    public abstract String getAttributeName();

    /** {@inheritDoc} **/
    @Override
    public abstract boolean canUpgrade();

    /** {@inheritDoc} **/
    @Override
    public abstract Cost getCost();

    /**
     * if it is not possible to upgrade the attribute, it throw an Exception.
     * 
     * @throws IllegalStateException
     */
    protected void verify() {
        if (!canUpgrade()) {
            throw new IllegalStateException();
        }
    }
}
