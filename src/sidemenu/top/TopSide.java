package sidemenu.top;

import java.util.LinkedList;
import java.util.List;
import java.util.Map.Entry;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import model.player.Player;
import model.resources.Resource;

/**
 * The view part of the top side of the side menu.
 */
public class TopSide {

    private static final String TURN_BUTTON = "End turn";

    private TopSideController controller;
    private final VBox top = new VBox();
    private final Button turn = new Button(TURN_BUTTON);
    private final List<Text> info = new LinkedList<>();

    /**
     * Starts the side menu.
     */
    public TopSide() {
        this.turn.setOnAction(e -> this.controller.nextTurn());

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
    
    /**
     * @param cont the controller for this view
     */
    public void setController(final TopSideController cont) {
        this.controller = cont;
    }

    /**
     * @return the top part of the side menu
     */
    public VBox getTopSide() {
        return this.top;
    }

    /**
     * Updates the view of the menu (Could be because of the current player changed
     * or his infos changed).
     * 
     * @param playerToBeShown the current player playing
     */
    public void update(final Player playerToBeShown) {
        this.draw(playerToBeShown);
    }

    /**
     * @param playerToBeShown the player to be shown infos from
     */
    private void draw(final Player playerToBeShown) {
        for (final Entry<Resource, Integer> entryset : this.controller.getResourceInfo().entrySet()) {
            info.add(new Text(entryset.getKey().toString() + ": " + entryset.getValue().toString()));
        }
    }
}
