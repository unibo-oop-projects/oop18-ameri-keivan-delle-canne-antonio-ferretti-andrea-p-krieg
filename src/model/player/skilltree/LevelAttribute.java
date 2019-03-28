package model.player.skilltree;

import java.util.List;
import java.util.Optional;
import model.Cost;
import model.objects.unit.Unit;

/**
 * classe per gli attributi che prevedono un aumento di livello.
 * 
 * @param <X> scrivere qualcosa.
 */
public abstract class LevelAttribute<X extends Unit> implements SkillTreeAttribute {

    private final String name;
    private int currentLevel;

    /**
     * LevelAttribute constructor.
     * 
     * @param name         of the attribute.
     * @param initialLevel is the initial level of the attribute.
     */
    public LevelAttribute(final String name, final int initialLevel) {
        this.name = name;
        this.currentLevel = initialLevel;
    }

    private void verify() {
        if (!canUpgrade()) {
            throw new IllegalStateException();
        }
    }

    abstract List<String> getObjectClasses();

    abstract Optional<X> getObject(int level);

    /**
     * @return un optional che indice, sa è empty() che non c'è abbiamo raggiunto il livello massimo.
     */
    protected Optional<X> getNewObject(){
        return getObject(currentLevel + 1);
    }

    /**
     * @return current level.
     */
    protected int getCurrentLevel() {
        return this.currentLevel;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getAttributeName() {
        verify();
        return name + getNewObject().get().getName();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void upgrade() {
        verify();
        this.currentLevel++;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean canUpgrade() {
        return getNewObject().isPresent();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Cost getCost() {
        verify();
        return getNewObject().get().getUnlockCost();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getCostToString() {
        return getCost().toString();
    }

}
