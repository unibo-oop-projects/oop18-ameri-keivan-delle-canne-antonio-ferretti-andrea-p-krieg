package application;

import controller.MainController;
import controller.MainControllerImpl;
import javafx.application.Application;
import javafx.stage.Stage;
import model.ModelControllerImpl;
import view.ViewControllerImpl;
import view.objects.FXObjectFactoryImpl;

public class Main extends Application {

	@Override
	public void start(Stage primaryStage) throws Exception {

		MainController main = new MainControllerImpl(new ViewControllerImpl(primaryStage, new FXObjectFactoryImpl()),
				new ModelControllerImpl());
		main.startApplication();

	}

	public static void main(String[] args) {
		launch(args);
	}

}
