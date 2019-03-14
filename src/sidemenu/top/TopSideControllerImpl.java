package sidemenu.top;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import controller.MainController;
import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import javafx.scene.Parent;
import model.ModelController;
import model.player.Player;
import model.resources.Resource;

/**
 * The logics behind the side menu.
 */
public class TopSideControllerImpl implements TopSideController {

    private Player currentPlayer;
    private final ModelController gameModel;
    private final TopSide topView;
    private MainController observer;

    /**
     * Initiates the logics part of the menu by passing the game model to call the
     * next Turn method on and to get the infos from.
     * 
     * @param model the model of the game
     * 
     * @param view  the top side view
     */
    public TopSideControllerImpl(final ModelController model, final TopSide view) {
        this.gameModel = model;
        this.topView = view;
        this.topView.setController(this);
    }

    @Override
    public void nextTurn() {
        this.notifyObserver();
    }

    @Override
    public void setCurrentPlayer() {
        this.currentPlayer = this.gameModel.getCurrentPlayer();
        this.topView.update(this.currentPlayer);
    }

    @Override
    public String getPlayerName() {
        return this.currentPlayer.getName();
    }

    @Override
    public void updateInfo() {
        this.setCurrentPlayer();
        this.topView.update(this.currentPlayer);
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

    @Override
    public void addObserver(final MainController obs) {
        this.observer = obs;
        System.out.println("Observer added");
    }

    @Override
    public void notifyObserver() {
        System.out.println(this.observer.toString() + " notified");
        this.observer.nextTurn();
    }
    
    public Parent retTop() {
        return this.topView.getTopSide();
    }
}
