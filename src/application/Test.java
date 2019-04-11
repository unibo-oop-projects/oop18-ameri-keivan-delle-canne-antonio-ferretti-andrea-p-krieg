package application;

import java.awt.ScrollPane;
import java.awt.peer.ScrollbarPeer;
import java.util.stream.Collectors;

import controller.ModelToViewConverterUtils;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.transform.Scale;
import javafx.stage.Stage;
import javafx.util.Pair;
import model.objects.terrains.BasicTerrain;
import util.Rectangle;
import util.RectangleImpl;
import view.map.GameMapBuilderFactory;
import view.map.GameMapBuilderFactoryFromBackground;

/**
 * Class that starts the application.
 */
public class Test extends Application {
    GameMapBuilderFactory mapFactory;
    AnchorPane anchor;
    BorderPane bp = new BorderPane();

    /** {@inheritDoc} **/
    @Override
    public void start(final Stage primaryStage) throws Exception {
        anchor = new AnchorPane();
        Rectangle<BasicTerrain> base = new RectangleImpl<>(6, 6, p -> new BasicTerrain());
        mapFactory = new GameMapBuilderFactoryFromBackground(base.toMap().entrySet().stream()
                .map(p -> new Pair<>(p.getKey(), ModelToViewConverterUtils.modelObjectToViewId(p.getValue())))
                .collect(Collectors.toMap(p -> p.getKey(), p -> p.getValue())));
        Scene newScene = new Scene(anchor);
        anchor.prefHeightProperty().bind(newScene.heightProperty());
        anchor.prefWidthProperty().bind(newScene.widthProperty());
        primaryStage.setScene(newScene);
        bp.prefHeightProperty().bind(anchor.heightProperty());
        bp.prefWidthProperty().bind(anchor.widthProperty());
        AnchorPane.setTopAnchor(bp, 0.0);
        AnchorPane.setBottomAnchor(bp, 0.0);
        AnchorPane.setLeftAnchor(bp, 0.0);
        AnchorPane.setRightAnchor(bp, 0.0);
        anchor.getChildren().clear();
        anchor.getChildren().add(bp);
        refresh(primaryStage);
    }

    private void refresh(Stage primaryStage) {
        GridPane bg = mapFactory.get().build();
        bg.setStyle("-fx-grid-lines-visible: true");
        bg.getChildren().forEach(c -> c.setOnMouseClicked(e -> refresh(primaryStage)));
        StackPane stack = new StackPane();
        stack.getChildren().addAll(new Label("Go!"));
     // Align the title Label at the bottom-center of the stackpane
        Label title = new Label();
        StackPane.setAlignment(title, Pos.BOTTOM_CENTER);

        // Create an 8 pixel margin around a listview in the stackpane
        ListView list = new ListView();
        StackPane.setMargin(list, new Insets(8,8,8,8));
        stack.getChildren().add(list);
        bp.setCenter(bg);
        bp.setLeft(stack);
//        bg.getChildren().forEach(c -> c.setOnMouseClicked(e -> refresh(primaryStage)));
//        bg.setStyle("-fx-grid-lines-visible: true");
//        bg.prefHeightProperty().bind(anchor.heightProperty());
//        bg.prefWidthProperty().bind(anchor.widthProperty());
//        AnchorPane.setTopAnchor(bg, 0.0);
//        AnchorPane.setBottomAnchor(bg, 0.0);
//        AnchorPane.setLeftAnchor(bg, 0.0);
//        AnchorPane.setRightAnchor(bg, 0.0);
        
        primaryStage.show();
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
