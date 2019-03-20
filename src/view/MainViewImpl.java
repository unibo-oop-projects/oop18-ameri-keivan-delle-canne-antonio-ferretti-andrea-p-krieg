package view;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * at each update, updates the user interface according to the actual state of
 * the view elements.
 */
public class MainViewImpl implements MainView {

    private static final double REDUCTION_OF_SIDE_MENU = 5;

    private final Stage stage;
    private final ViewElement topLeft;
    private final ViewElement bottomLeft;
    private final ViewElement center;
    private final BorderPane root;

    /**
     * 
     * @param stage
     * @param upLeft
     * @param downLeft
     * @param center
     */
    public MainViewImpl(final Stage stage, final ViewElement upLeft, final ViewElement downLeft,
            final ViewElement center) {
        this.root = new BorderPane();
        this.stage = stage;
        this.center = center;
        this.topLeft = upLeft;
        this.bottomLeft = downLeft;
    }
    
    

    @Override
    public void update() {
        root.setCenter(this.center.get());
        root.setLeft(getSide());
        Scene scene = new Scene(root);
        this.stage.setScene(scene);
        this.stage.show();
    }

    // TODO ferro e keivan, returns a region consisting in the side menu
    private Region getSide() {
        final BorderPane split = new BorderPane();
        split.prefHeightProperty().bind(this.root.heightProperty());
        split.prefWidthProperty().bind(this.root.widthProperty().divide(REDUCTION_OF_SIDE_MENU));
        final VBox top = (VBox) this.topLeft.get();
        final VBox bottom = (VBox) this.bottomLeft.get();
        split.setTop(top);
        split.setBottom(bottom);

        top.prefHeightProperty().bind(split.heightProperty().divide(2));
        top.prefWidthProperty().bind(split.widthProperty());

        return split;
    }

}
