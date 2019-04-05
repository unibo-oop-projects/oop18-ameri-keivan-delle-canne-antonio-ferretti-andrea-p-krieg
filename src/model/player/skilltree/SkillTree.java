package model.player.skilltree;

import java.util.List;

/**
 * skill tree iniziale. da aggiungere poi: - boost risorse. - potenziamento
 * difesa.
 */
public interface SkillTree {

    /**
     * @return la lista degli attributi.
     */
    List<SkillTreeAttribute> getAllAttributes();

    /**
     * @return la lista degli attributi upgradabili.
     */
    List<SkillTreeAttribute> getUpgradebleAttributes();
    
    void upgradeAttribute(SkillTreeAttribute attribute);

}
