package view;

import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.image.Image;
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
    private boolean firstDraw = true;

    /**
     * 
     * @param stage
     * @param upLeft
     * @param downLeft
     * @param center
     */
    public MainViewImpl(final Stage stage, final ViewElement upLeft, final ViewElement downLeft,
            final ViewElement center) {
//        this.root = new BorderPane();
        this.stage = stage;
        this.center = center;
        this.topLeft = upLeft;
        this.bottomLeft = downLeft;
    }

    /** {@inheritDoc} **/
    @Override
    public void update() {
        final BorderPane root = new BorderPane();
        if (!firstDraw) {
            // dimension set in function of the actual scene dimensions
            root.setPrefSize(stage.getScene().getWidth(), stage.getScene().getHeight());
        } else {
            // dimension set in function of the screen
            Rectangle2D primaryScreenBounds = Screen.getPrimary().getVisualBounds();
            stage.setX(primaryScreenBounds.getMinX() / 2);
            stage.setY(primaryScreenBounds.getMinY() / 2);
            stage.setWidth(primaryScreenBounds.getWidth() / 2);
            stage.setHeight(primaryScreenBounds.getHeight() / 2);
            firstDraw = false;
        }
        root.prefHeightProperty().bind(stage.heightProperty());
        root.prefWidthProperty().bind(stage.widthProperty());
        Region cent = this.center.get();
        cent.prefHeightProperty().bind(stage.heightProperty());
        cent.prefWidthProperty().bind(stage.widthProperty());
        root.setCenter(cent);
        root.setLeft(getSide());
        Scene scene = new Scene(root);
//        root.prefHeightProperty().bind(scene.heightProperty());
//        root.prefWidthProperty().bind(scene.widthProperty());
        stage.getIcons().add(new Image(MENU_ICON));
        this.stage.setScene(scene);
        this.stage.show();
    }

    private Region getSide() {
        final BorderPane split = new BorderPane();
        split.prefHeightProperty().bind(this.stage.heightProperty());
        split.prefWidthProperty().bind(this.stage.widthProperty().divide(REDUCTION_OF_SIDE_MENU));
        final VBox top = (VBox) this.topLeft.get();
        final VBox bottom = (VBox) this.bottomLeft.get();
        split.setTop(top);
        split.setBottom(bottom);

        top.prefHeightProperty().bind(split.heightProperty().divide(2));
        top.prefWidthProperty().bind(split.widthProperty());

        bottom.prefHeightProperty().bind(split.heightProperty().divide(2));
        bottom.prefWidthProperty().bind(split.widthProperty());

        return split;
    }

}
