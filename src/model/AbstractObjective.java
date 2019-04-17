package model;

import model.map.ObservableGameMap;
import model.player.Player;

/**
 * Models each Objective that has a description and a check of.
 */
public abstract class AbstractObjective implements Objective {

    private final String description;

    /**
     * @param description the description of this Objective
     */
    public AbstractObjective(final String description) {
        this.description = description;
    }

    /** {@inheritDoc} **/
    @Override
    public String getDescription() {
        return this.description;
    }

    /** {@inheritDoc} **/
    @Override
    public abstract boolean isCompleted(ObservableGameMap actualGameMap, Player player);

    /** {@inheritDoc} **/
    @Override
    public String toString() {
        return this.getDescription();
    }

}
