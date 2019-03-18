package view;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.stage.Stage;

/**
 * at each update, updates the user interface according to the actual state of
 * the view elements.
 */
public class MainViewImpl implements MainView {

    private final Stage stage;
    private final ViewElement upLeft;
    private final ViewElement downLeft;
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
        this.upLeft = upLeft;
        this.downLeft = downLeft;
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
        return null;
    }

}
