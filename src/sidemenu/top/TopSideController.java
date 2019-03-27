package sidemenu.top;

import java.util.List;
import java.util.Map;

import controller.MainController;
import model.player.SkillTreeAttribute;
import model.resources.Resource;

/**
 * The logics behind the view part of the menu.
 */
public interface TopSideController {

    /**
     * The response for the click on End turn button.
     */
    void nextTurn();

    /**
     * Whenever the current player's info changes has to update the view.
     */
    void updateInfo();

    /**
     * Sets the current player to be shown.
     */
    void setCurrentPlayer();

    /**
     * @return the name of the current player.
     */
    String getPlayerName();

    /**
     * AMERI.
     * 
     * @return a list of skilltree attributes.
     */
    List<SkillTreeAttribute> getSkillTreeAttributes();

    /**
     * AMERI.
     * 
     * @return size of list of skilltree attributes.
     */
    int getRowsNumber();
    
    /**
     * AMERI.
     * @param attribute to upgrade.
     */
    void upgradeAttribute(SkillTreeAttribute attribute);
    
    /**
     * AMERI.
     * @param attribute to verify if can be upgrade.
     * @return true if there are enough resource.
     */
    boolean hasEnoughResourcesToUpgradeAttribute(SkillTreeAttribute attribute);

    /**
     * @return the map to get from the resource and its quantity to be shown
     */
    Map<Resource, Integer> getResourceInfo();

    /**
     * @param obs the observer for this controller
     */
    void addObserver(MainController obs);

    /**
     * Notifies the observer.
     */
    void notifyObserver();
}
