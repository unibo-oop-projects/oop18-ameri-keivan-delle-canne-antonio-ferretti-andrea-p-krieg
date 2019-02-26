package application;

import java.util.List;

import controller.MainController;
import controller.MainControllerImpl;
import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import javafx.application.Application;
import javafx.stage.Stage;
import model.ModelControllerImpl;
import model.objects.unit.Unit;
import view.ViewControllerImpl;
import view.objects.ImageFactoryWithCache;

/**
 *Class that starts the application.
 */
public class Main extends Application {

    @Override
    public void start(final Stage primaryStage) throws Exception {
        MainController main = new MainControllerImpl(new ViewControllerImpl(primaryStage, new ImageFactoryWithCache()),
                new ModelControllerImpl());
        main.startGame();
    }

    /**
     * The main method.
     * 
     * @param args not used
     */
    public static void main(final String[] args) {
        launch(args);
    }

}
