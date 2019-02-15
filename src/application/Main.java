package application;

import controller.MainController;
import controller.MainControllerImpl;
import javafx.application.Application;
import javafx.stage.Stage;
import model.ModelControllerImpl;
import view.ViewControllerImpl;
import view.objects.FXObjectFactoryWithCashImpl;

/**
 *the application starts here.
 */
public class Main extends Application {

    @Override
    public void start(final Stage primaryStage) throws Exception {

        MainController main = new MainControllerImpl(new ViewControllerImpl(primaryStage, new FXObjectFactoryWithCashImpl()),
                new ModelControllerImpl());
        main.startGame();
    }

    /**
     * the main method.
     * 
     * @param args not used
     */
    public static void main(final String[] args) {
        launch(args);
    }

}
