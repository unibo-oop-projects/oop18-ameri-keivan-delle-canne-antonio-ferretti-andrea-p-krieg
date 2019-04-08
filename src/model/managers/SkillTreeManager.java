package model.managers;

import java.util.List;

import model.player.Player;
import model.player.skilltree.SkillTree;
import model.player.skilltree.SkillTreeAttribute;

/**
 * Interface of SkillTree manager.
 *
 */
public interface SkillTreeManager {

    /**
     * @param player who owns a skilltree.
     * @return a List of all attributes in the player's skilltree.
     */
    List<SkillTreeAttribute> getAllPlayerAttributes(Player player);
    
    /**
     * @param player who owns a skilltree.
     * @return a List of all attributes in the player's skilltree that haven't reached the maximum level.
     */
    List<SkillTreeAttribute> getUpgradeblePlayerAttributes(Player player);

    /**
     * @param player    player who owns a skilltree.
     * @param attribute in the player's skilltree.
     * @throws IllegalStateExe
     */
    void upgradePlayerAttribute(Player player, SkillTreeAttribute attribute);
    
}
