package application;

import javafx.application.Application;
import javafx.stage.Stage;
import startmenu.view.ViewController;
import startmenu.view.ViewControllerImpl;

public class MainMenu extends Application {

    public void start(final Stage stage) throws Exception {
        ViewController view = new ViewControllerImpl(stage);
        view.draw();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
