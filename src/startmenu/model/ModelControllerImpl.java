package startmenu.model;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import application.StartGameMenu;
import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import javafx.stage.Stage;
import model.GameRules;

/**
 * Handles the communications by the controller.
 */
public class ModelControllerImpl implements ModelController {

    private final StartGameMenu gameMenu;

    /**
     * Initiate the model.
     */
    public ModelControllerImpl() {
        this.gameMenu = new StartGameMenu();
    }

    /** {@inheritDoc} **/
    @Override
    public void callGameMenu() {
        try {
            gameMenu.start(new Stage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** {@inheritDoc} **/
    @Override
    public List<GameRules> getGameMode() {
        return Collections.unmodifiableList(this.getGameRules());
    }

    /**
     * @return the list of GameRules implemented
     */
    private List<GameRules> getGameRules() {
        final List<GameRules> gameRules = new LinkedList<>();
        try (ScanResult scanResult = new ClassGraph().enableAllInfo().whitelistPackages("model").scan()) {
            ClassInfoList widgetClasses = scanResult.getClassesImplementing("model.GameRules");
            List<String> widgetClassNames = widgetClasses.getNames();

            widgetClassNames.forEach(i -> {
                try {
                    final Class<?> clazz = Class.forName(i);
                    final GameRules rule = (GameRules) clazz.getDeclaredMethod("get" + clazz.getSimpleName()).invoke(clazz);
                    gameRules.add((GameRules) rule);
                } catch (ClassNotFoundException e) {
                    throw new IllegalAccessError();
                } catch (SecurityException e) {
                    e.printStackTrace();
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                } catch (IllegalArgumentException e) {
                    e.printStackTrace();
                } catch (InvocationTargetException e) {
                    e.printStackTrace();
                } catch (NoSuchMethodException e) {
                    e.printStackTrace();
                }
            });
        }
        return gameRules;
    }

}
