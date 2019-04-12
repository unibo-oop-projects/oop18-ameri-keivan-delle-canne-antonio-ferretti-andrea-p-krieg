package model;

import java.util.List;

import model.objects.unit.Unit;
import model.player.skilltree.SkillTreeAttribute;

/**
 * TODO keivan commands regarding the skill-tree.
 */
public interface SkillTreeCommands {
    /**
     * AMERI.	NON SO SE è GIUSTO QUI
     * 
     * @return a list of all possible unit that a player can create 
     */
    List<Unit> getPossibleUnit();

    /**
     * AMERI. TODO rename skillTreeAttribute in skill.
     * 
     * @return a list of skill attributes.
     */
    List<SkillTreeAttribute> getSkillTreeUpgradableAttribute();

    /**
     * AMERI.
     * @param attributeToUpgrade.
     * @return true if the attributeToUpgrade can be upgrade.
     */
    boolean canUpgradeAttribute(SkillTreeAttribute attributeToUpgrade);

    /**
     * AMERI.
     * 
     * @param attribute to upgrade.
     * @throws IllegalArgumentException if attribute can't be upgrade.
     */
    void upgradeAttribute(SkillTreeAttribute attribute);

}
