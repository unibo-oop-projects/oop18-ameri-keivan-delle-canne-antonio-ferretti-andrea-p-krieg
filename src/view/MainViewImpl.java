package view;

import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Screen;
import javafx.stage.Stage;

/**
 * at each update, updates the user interface according to the actual state of
 * the view elements.
 */
public class MainViewImpl implements MainView {

    private static final double REDUCTION_OF_SIDE_MENU = 5;
    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String MENU_ICON = "menu" + SEPARATOR + "window_icon.png";

    private final Stage stage;
    private final ViewElement topLeft;
    private final ViewElement bottomLeft;
    private final ViewElement center;
    private final BorderPane root;
    private final BorderPane side;
    private final AnchorPane anchor;

    /**
     * @param stage    the primary stage
     * 
     * @param upLeft   the top side menu
     * 
     * @param downLeft the down side menu
     * 
     * @param center   the center of the stage (the map)
     */
    public MainViewImpl(final Stage stage, final ViewElement upLeft, final ViewElement downLeft,
            final ViewElement center) {
        this.anchor = new AnchorPane();
        this.root = new BorderPane();
        this.side = new BorderPane();
        this.stage = stage;
        this.center = center;
        this.topLeft = upLeft;
        this.bottomLeft = downLeft;

        root.prefHeightProperty().bind(stage.heightProperty());
        root.prefWidthProperty().bind(stage.widthProperty());

        side.prefWidthProperty().bind(this.stage.widthProperty().divide(REDUCTION_OF_SIDE_MENU));
        side.prefHeightProperty().bind(this.stage.heightProperty());

        Rectangle2D primaryScreenBounds = Screen.getPrimary().getVisualBounds();
        stage.setX(primaryScreenBounds.getMinX() / 2);
        stage.setY(primaryScreenBounds.getMinY() / 2);
        stage.setWidth(primaryScreenBounds.getWidth() / 2);
        stage.setHeight(primaryScreenBounds.getHeight() / 2);

        AnchorPane.setTopAnchor(root, 0.0);
        AnchorPane.setBottomAnchor(root, 0.0);
        AnchorPane.setLeftAnchor(root, 0.0);
        AnchorPane.setRightAnchor(root, 0.0);
        anchor.getChildren().add(root);
        Scene scene = new Scene(anchor);
//        root.prefHeightProperty().bind(scene.heightProperty());
//        root.prefWidthProperty().bind(scene.widthProperty());
        stage.getIcons().add(new Image(MENU_ICON));
        this.stage.setScene(scene);
    }

    /** @{inheritDoc} **/
    @Override
    public void update() {

        updateSide();
        final Region center = this.center.get();
        center.prefHeightProperty().bind(stage.heightProperty());
        center.prefWidthProperty().bind(stage.widthProperty().divide(1 - REDUCTION_OF_SIDE_MENU));
        // stage.widthProperty.addListener
        // stage.heightProperty.addListener
        root.setCenter(center);// problema qui
        root.setLeft(this.side);// problema qui
        this.stage.show();
    }

    private void updateSide() {
        final VBox top = (VBox) this.topLeft.get();
        final VBox bottom = (VBox) this.bottomLeft.get();

        top.prefHeightProperty().bind(side.heightProperty().divide(2));
        top.prefWidthProperty().bind(side.widthProperty());

        bottom.prefHeightProperty().bind(side.heightProperty().divide(2));
        bottom.prefWidthProperty().bind(side.widthProperty());

        side.setTop(top);
        side.setBottom(bottom);
    }

}
