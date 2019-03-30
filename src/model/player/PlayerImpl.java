package model.player;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import model.Objective;
import model.player.skilltree.SkillTree;
import model.player.skilltree.SkillTreeImpl;
import model.races.Race;
import model.resources.Resource;

/**
 * The player for the current game.     FORNIRE DOC DI CLASSGRAPH
 */
public class PlayerImpl implements Player {

    private final String name;
    private final int id;
    private final Race race;
    private final Objective objective;
    private final SkillTree skillTree;

    /**
     * Initialize the player with its informations.
     * 
     * @param name          the name of the player
     * 
     * @param id            the unique identifier of the player
     * 
     * @param race          the race of the player
     * 
     * @param objective     the objective of the player
     * 
     * @param initialValues the initial values of each resource
     */
    public PlayerImpl(final String name, final int id, final Race race, final Objective objective) {
        this.name = name;
        this.id = id;
        this.race = race;
        this.objective = objective;
        this.skillTree = new SkillTreeImpl(this);
    }
    
    /**{@inheritDoc}**/@Override
    public String getName() {
        return this.name;
    }

    /**{@inheritDoc}**/@Override
    public int getId() {
        return this.id;
    }

    /**{@inheritDoc}**/@Override
    public Race getRace() {
        return this.race;
    }

    /**{@inheritDoc}**/@Override
    public Objective getObjective() {
        final Objective returnObjective = this.objective;
        return returnObjective;
    }

    /**
     * @return the description of the Player
     */
    public String toString() {
        return "Player " + this.id + "\nName: " + this.name + ", Race: " + this.race.getRaceName()
                + ", Resources:\n";
    }

    /**
     * @param other the player to be compared
     * 
     * @return whether this player is the same of the one passed
     */
    public boolean equals(final Player other) {
        return this.id == other.getId();
    }

    /**{@inheritDoc}**/@Override
    public SkillTree getSkillTree() {
        return this.skillTree;
    }
}
