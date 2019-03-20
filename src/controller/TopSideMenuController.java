package controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import model.ModelController;
import model.resources.Resource;
import view.UpdatableView;

/**
 * The controller of the top side of the side menu.
 */
public class TopSideMenuController extends SecondaryControllerImpl {

    private final ModelController gameModel;

    /**
     * @param view  the view related to this controller
     * 
     * @param model the model of the game
     */
    public TopSideMenuController(final UpdatableView view, final ModelController model) {
        super(view);
        this.gameModel = model;
    }

    /**
     * @return the map initialized with every Resource implemented
     */
    public Map<Resource, Integer> getResourceInfo() {
        final Map<Resource, Integer> resourcesMap = new HashMap<>();
        try (ScanResult scanResult = new ClassGraph().enableAllInfo().whitelistPackages("model.resources").scan()) {
            ClassInfoList widgetClasses = scanResult.getClassesImplementing("model.resources.Resource");
            List<String> widgetClassNames = widgetClasses.getNames();

            widgetClassNames.forEach(i -> {
                try {
                    final Class<?> clazz = Class.forName(i);
                    final Object object = clazz.newInstance();
                    resourcesMap.put((Resource) object,
                            this.gameModel.getCurrentPlayer().getResource((Resource) object));
                } catch (ClassNotFoundException e) {
                    throw new IllegalAccessError();
                } catch (InstantiationException | IllegalAccessException e) {
                    e.printStackTrace();
                }
            });
        }
        return resourcesMap;
    }

    /**
     * @return the name of the current turn player
     */
    public String getPlayerName() {
        return this.gameModel.getCurrentPlayer().getName();
    }
}
