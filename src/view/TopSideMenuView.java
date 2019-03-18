package view;

import java.util.LinkedList;
import java.util.List;
import java.util.Map.Entry;

import controller.SecondaryController;
import controller.TopSideMenuController;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import model.player.Player;
import model.resources.Resource;
import sidemenu.top.TopSideController;

/**
 * The graphical part of the top side of the side menu.
 */
public class TopSideMenuView implements SecondaryViewImpl {

    private static final String TURN_BUTTON = "End turn";

    private final TopSideMenuController controller;
    private final VBox top = new VBox();
    private final Button turn = new Button(TURN_BUTTON);
    private final List<Text> info = new LinkedList<>();

    /**
     * Starts the side menu.
     * 
     * @param controller the controller of this view
     */
    public TopSideMenuView(final TopSideMenuController controller) {
        this.controller = controller;

        this.turn.setOnAction(e -> this.controller.notifyObserver());

        this.top.setPadding(new Insets(8));
        this.top.setSpacing(8);

        for (int i = 0; i < 8; i++) {
            Text text = new Text(String.valueOf(i));
            info.add(text);
            top.getChildren().add(text);
        }

        /*
         * info.stream().forEach(e -> {
         * e.paddingProperty().bind(this.top.paddingProperty());
         * e.prefHeightProperty().bind(this.top.heightProperty());
         * e.prefWidthProperty().bind(this.top.widthProperty());
         * top.getChildren().add(e); VBox.setVgrow(e, Priority.NEVER); });
         */

        this.top.getChildren().add(this.turn);
    }

    @Override
    public void update() {
        this.draw();
    }

    /**
     * Draws the menu with the actual player's info.
     */
    private void draw() {
        for (final Entry<Resource, Integer> entryset : this.controller.getResourceInfo().entrySet()) {
            info.add(new Text(entryset.getKey().toString() + ": " + entryset.getValue().toString()));
        }
    }

    @Override
    public Region get() {
        // TODO Auto-generated method stub
        return null;
    }

}
