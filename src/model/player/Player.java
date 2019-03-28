package model.player;

import java.util.Map;

import model.Objective;
import model.player.skilltree.SkillTree;
import model.races.Race;
import model.resources.Resource;

/**
 * This interface models a Player for the current game.
 */
public interface Player {
    /**
     * 
     * @return the name of the player
     */
    String getName();

    /**
     * 
     * @return the unique identifier of the player
     */
    int getId();

    /**
     * 
     * @return the tribe of the player
     */
    Race getRace();

    /**
     * 
     * @return the objective of the player
     */
    Objective getObjective();

    /**
     * AMERI.
     * 
     * @return player's skilltree;
     */
    SkillTree getSkillTree();

}
