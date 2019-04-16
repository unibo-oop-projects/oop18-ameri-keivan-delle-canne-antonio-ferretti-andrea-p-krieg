package view;

import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.SplitPane;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Pair;

/**
 * at each update, updates the user interface according to the actual state of
 * the view elements.
 */
public class MainViewImpl implements MainView {

    private static final double REDUCTION_OF_SIDE_MENU = 5;
    private static final double SIZE_REDUCTION = 1.3;
    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String MENU_ICON = "menu" + SEPARATOR + "window_icon.png";

    private final Stage stage;
    private final ViewElement topLeft;
    private final ViewElement bottomLeft;
    private final ViewElement center;

    private final BorderPane root;
    private final VBox side;
    private final AnchorPane anchor;
    // TODO provare senza anchor interne e fare mappa con scroll pane, cercare
    // tutorial scroll pane

    /**
     * @param stage    the primary stage
     * 
     * @param upLeft   the top side menu
     * 
     * @param downLeft the down side menu
     * 
     * @param center   the center of the stage (the map)
     */
    public MainViewImpl(final Pair<Double, Double> screenDimension, final ViewElement upLeft,
            final ViewElement downLeft, final ViewElement center) {
        this.anchor = new AnchorPane();
        this.root = new BorderPane();
        this.side = new VBox();
        this.stage = new Stage();
        this.stage.setHeight(screenDimension.getKey());
        this.stage.setWidth(screenDimension.getValue());
        this.center = center;
        this.topLeft = upLeft;
        this.bottomLeft = downLeft;

//        root.prefHeightProperty().bind(anchor.heightProperty());
//        root.prefWidthProperty().bind(anchor.widthProperty());
//        anchor.prefHeightProperty().bind(stage.heightProperty());
//        anchor.prefWidthProperty().bind(stage.widthProperty());
//        middleAnchor.prefHeightProperty().bind(root.heightProperty());
//        middleAnchor.prefWidthProperty().bind(root.widthProperty());
//        sideAnchor.prefHeightProperty().bind(root.heightProperty());
//        sideAnchor.prefWidthProperty().bind(root.widthProperty());
//        side.prefWidthProperty().bind(this.root.widthProperty().divide(REDUCTION_OF_SIDE_MENU));
//        side.prefHeightProperty().bind(this.root.heightProperty());

//        root.setCenter(middleAnchor);
//        root.setLeft(sideAnchor);

        Rectangle2D primaryScreenBounds = Screen.getPrimary().getVisualBounds();
//        stage.setX(primaryScreenBounds.getMinX() / 2);
//        stage.setY(primaryScreenBounds.getMinY() / 2);
        stage.setMinWidth(primaryScreenBounds.getWidth() / SIZE_REDUCTION);
        stage.setMinHeight(primaryScreenBounds.getHeight() / SIZE_REDUCTION);

        Scene scene = new Scene(anchor);
        anchor.prefHeightProperty().bind(scene.heightProperty());
        anchor.prefWidthProperty().bind(scene.widthProperty());
        root.prefHeightProperty().bind(anchor.heightProperty());
        root.prefWidthProperty().bind(anchor.widthProperty());
        AnchorPane.setTopAnchor(root, 0.0);
        AnchorPane.setBottomAnchor(root, 0.0);
        AnchorPane.setLeftAnchor(root, 0.0);
        AnchorPane.setRightAnchor(root, 0.0);
        anchor.getChildren().clear();
        anchor.getChildren().add(root);
        updateSide();

        stage.getIcons().add(new Image(MENU_ICON));
        this.stage.setScene(scene);
    }

    /** @{inheritDoc} **/
    @Override
    public void update() {

        updateCenter();
//        updateSide();
//        middleAnchor.getChildren().clear();
//        middleAnchor.getChildren().addAll(center);
//        root.setCenter(center);// problema qui
//        root.setLeft(this.side);// problema qui
//        stage.widthProperty().addListener(e -> anchor.setPrefWidth(stage.getWidth()));
//        stage.heightProperty().addListener(e -> anchor.setPrefHeight(stage.getHeight()));
        this.stage.show();
    }

    private void updateSide() {// TODO da sistemare, usare un pane adeguato
        final VBox top = (VBox) this.topLeft.get();
        final VBox bottom = (VBox) this.bottomLeft.get();

        top.setMinHeight(side.getHeight() / 2);
        bottom.setMinHeight(side.getHeight() / 2);

        top.prefHeightProperty().bind(side.heightProperty().divide(2));
        top.prefWidthProperty().bind(side.widthProperty());

        bottom.prefHeightProperty().bind(side.heightProperty().divide(2));
        bottom.prefWidthProperty().bind(side.widthProperty());

        side.getChildren().addAll(top, bottom);
//        VBox.setVgrow(top, Priority.ALWAYS);
//        VBox.setVgrow(bottom, Priority.ALWAYS);
//        top.setMaxHeight(side.getHeight() / 2);
//        bottom.setMaxHeight(side.getHeight() / 2);

        side.prefHeightProperty().bind(root.heightProperty());
        side.prefWidthProperty().bind(root.widthProperty().divide(REDUCTION_OF_SIDE_MENU));

        this.root.setLeft(side);
    }

    private void updateCenter() {
        final Region center = this.center.get();
//        center.prefHeightProperty().bind(root.heightProperty());
//        center.prefWidthProperty().bind(root.widthProperty());
        AnchorPane anchoras = new AnchorPane();
        AnchorPane.setBottomAnchor(center, 0.0);
        AnchorPane.setLeftAnchor(center, 0.0);
        AnchorPane.setRightAnchor(center, 0.0);
        AnchorPane.setTopAnchor(center, 0.0);
        anchoras.getChildren().add(center);

        this.root.setCenter(anchoras);
    }

}
