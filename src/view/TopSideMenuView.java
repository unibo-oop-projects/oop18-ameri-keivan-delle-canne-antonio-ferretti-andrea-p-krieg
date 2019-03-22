package view;

import java.util.Map.Entry;

import controller.MapController;
import controller.TopSideMenuController;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import model.resources.Resource;
import sidemenu.top.TopSideController;

/**
 * The graphical part of the top side of the side menu.
 */
public class TopSideMenuView implements SecondaryView {

    private static final Font FONT = Font.font("", FontWeight.BOLD, 15);
    private static final String TURN_BUTTON = "End turn";

    private TopSideMenuController controller;
    private final VBox top = new VBox();
    private final Button turn = new Button(TURN_BUTTON);
    private final TextArea info = new TextArea();
    private boolean controllerSet;

    /**
     * Starts the side menu.
     */
    public TopSideMenuView() {
        this.top.setPadding(new Insets(8));
        this.top.setSpacing(8);

        /*
         * info.stream().forEach(e -> {
         * e.paddingProperty().bind(this.top.paddingProperty());
         * e.prefHeightProperty().bind(this.top.heightProperty());
         * e.prefWidthProperty().bind(this.top.widthProperty());
         * top.getChildren().add(e); VBox.setVgrow(e, Priority.NEVER); });
         */

        this.info.setFont(FONT);
        this.info.setEditable(false);
        this.top.getChildren().add(this.info);
        this.top.getChildren().add(this.turn);
    }

    public void setMenuController(final TopSideMenuController controller) {
        if (this.controllerSet) {
            throw new IllegalStateException();
        }
        this.controller = controller;
        this.controllerSet = true;
        this.turn.setOnAction(e -> this.controller.notifyObserver());
    }

    @Override
    public void update() {
        this.draw();
    }

    /**
     * Draws the menu with the actual player's info.
     */
    private void draw() {
        info.setText(this.controller.getPlayerName());
        for (final Entry<Resource, Integer> entryset : this.controller.getResourceInfo().entrySet()) {
            info.setText(info.getText() + "\n" + entryset.getKey().getName() + ": " + entryset.getValue().toString());
        }
    }

    @Override
    public Region get() {
        return this.top;
    }

}
