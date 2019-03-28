package model.player.skilltree;

import model.Cost;

/**
 * interfaccia dei vari attributi incrementabili dello skilltree.
 *
 */
public interface SkillTreeAttribute {

    /**
     * @return attribute name.
     */
    String getAttributeName();

    /**
     * upgrade the attribute.
     */
    void upgrade();

    /**
     * @return false if the attribute has reach the maximum level.
     */
    boolean canUpgrade();

    /**
     * @return cost of upgrade.
     */
    Cost getCost();

    /**
     * @return string che rappresenta il costo dell'upgrade.
     */
    String getCostToString();

}
