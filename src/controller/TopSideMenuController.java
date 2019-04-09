package controller;

import java.util.List;
import java.util.Map;

import model.ModelController;
import model.player.skilltree.SkillTreeAttribute;
import model.resources.Resource;
import view.UpdatableView;

/**
 * The controller of the top side of the side menu.
 */
public class TopSideMenuController extends SecondaryControllerImpl {

    private final ModelController model;
    private final OverlayViewController overlayViewController;

    /**
     * @param view  the view related to this controller
     * 
     * @param model the model of the game
     */
    public TopSideMenuController(final UpdatableView view, final ModelController model, final OverlayViewController cont) {
        super(view);
        this.model = model;
        this.overlayViewController = cont;
    }

    /**
     * @return the string representation of the current turn
     *         player
     */
    public String getPlayerInfo() {
        return this.model.getPlayerInfo();
    }

    /**
     * @return the name of the current turn player
     */
    public String getPlayerName() {
        return this.model.getCurrentPlayer().getName();
    }

    /**Ameri.
     * @return a list of skilltree attributes.
     */
    public List<SkillTreeAttribute> getSkillTreeUpgradableAttributes() {
        return model.getSkillTreeUpgradableAttribute();
    }

    /**Ameri.
     * @return the Skilltree attributes list size.
     */
    public int getSkillTreeUpgradableAttributesSize() {
        return model.getSkillTreeUpgradableAttributeSize();
    }

    /**Ameri.
     * @param attribute to upgrade.
     */
    public void upgradeAttribute(final SkillTreeAttribute attribute) {
        model.upgradeAttribute(attribute);
        super.notifyObserver();
    }

    /**
     * Ameri.
     * @param attribute to verify.
     * @return true if there are enough resources to upfate the attribute.
     */
    public boolean hasEnoughResourcesToUpgradeAttribute(final SkillTreeAttribute attribute) {
        return model.hasEnoughResources(attribute.getCost());
    }

    /** {@inheritDoc} **/
    @Override
    public void notifyObserver() {
        this.model.nextTurn();
        super.notifyObserver();
    }
}
