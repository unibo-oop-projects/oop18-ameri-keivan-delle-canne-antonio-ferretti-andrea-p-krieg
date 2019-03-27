package sidemenu.top;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import controller.MainController;
import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import model.ModelController;
import model.player.Player;
import model.player.SkillTreeAttribute;
import model.resources.Resource;

/**
 * The logics behind the side menu.
 */
public class TopSideControllerImpl implements TopSideController {

    private Player currentPlayer;
    private final ModelController model;
    private final TopSide topView;
    private MainController observer;

    /**
     * Initiates the logics part of the menu by passing the game model to call the
     * next Turn method on and to get the info from.
     * 
     * @param model the model of the game
     * 
     * @param view  the top side view
     */
    public TopSideControllerImpl(final ModelController model, final TopSide view) {
        this.model = model;
        this.topView = view;
        this.topView.setController(this);
    }

    /** {@inheritDoc} **/
    @Override
    public void nextTurn() {
        this.notifyObserver();
    }

    /** {@inheritDoc} **/
    @Override
    public void setCurrentPlayer() {
        this.currentPlayer = this.model.getCurrentPlayer();
        this.topView.update(this.currentPlayer);
    }

    /** {@inheritDoc} **/
    @Override
    public String getPlayerName() {
        return this.currentPlayer.getName();
    }

    /** {@inheritDoc} **/
    @Override
    public void updateInfo() {
        this.setCurrentPlayer();
        this.topView.update(this.currentPlayer);
    }

    /**
     * @return the map initialized with every Resource implemented
     */
    @Override
    public Map<Resource, Integer> getResourceInfo() {
        final Map<Resource, Integer> resourcesMap = new HashMap<>();
        try (ScanResult scanResult = new ClassGraph().enableAllInfo().whitelistPackages("model.resources").scan()) {
            ClassInfoList widgetClasses = scanResult.getClassesImplementing("model.resources.Resource");
            List<String> widgetClassNames = widgetClasses.getNames();

            widgetClassNames.forEach(i -> {
                try {
                    final Class<?> clazz = Class.forName(i);
                    final Object object = clazz.newInstance();
                    resourcesMap.put((Resource) object, this.currentPlayer.getResource((Resource) object));
                } catch (ClassNotFoundException e) {
                    throw new IllegalAccessError();
                } catch (InstantiationException | IllegalAccessException e) {
                    e.printStackTrace();
                }
            });
        }
        return resourcesMap;
    }

    /** {@inheritDoc} **/
    @Override
    public List<SkillTreeAttribute> getSkillTreeAttributes() {
        return model.getSkillTreeAttribute();
    }

    /** {@inheritDoc} **/
    @Override
    public int getRowsNumber() {
        return model.getSkillTreeAttributeSize();
    }

    /** {@inheritDoc} **/
    @Override
    public void upgradeAttribute(final SkillTreeAttribute attribute) {
        model.upgradeAttribute(attribute);
    }

    /** {@inheritDoc} **/
    @Override
    public boolean hasEnoughResourcesToUpgradeAttribute(final SkillTreeAttribute attribute) {
        if (attribute.getCost().isPresent()) {
            return model.hasEnoughResources(attribute.getCost().get());
        }
        return true;
    }

    /** {@inheritDoc} **/
    @Override
    public void addObserver(final MainController obs) {
        this.observer = obs;
        System.out.println("Observer added");
    }

    /** {@inheritDoc} **/
    @Override
    public void notifyObserver() {
        System.out.println(this.observer.toString() + " notified");
        this.observer.update();
    }

}
