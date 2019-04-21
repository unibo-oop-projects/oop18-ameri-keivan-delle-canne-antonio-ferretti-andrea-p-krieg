package view;

import java.util.stream.IntStream;

import controller.TopSideMenuController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 * The graphical part of the top side of the side menu.
 */
public class TopSideMenuView extends SideMenuViewAbstract {

    private static final String TURN_BUTTON = "End turn";
    private static final String SKILLTREE_BUTTON = "Skilltree";
    private static final String EXIT_GAME_BUTTON = "Exit";
    private static final String RESET_BUTTON = "Reset";
    private static final String RESTART_BUTTON = "Restart";
    private static final double MULTIPLIER_PER_FONT = 3;
    private static final double FLOW_PANE_H_GAP = 15;
    private static final double FLOW_PANE_WIDTH = 150;

    private static final String GRID_BUTTON_TEXT = "Unlock";

    private boolean controllerSet;
    private int lines;

    private TopSideMenuController controller;

    /**
     * Draws the menu with the actual player's info.
     */
    private void draw() {
        final HBox buttonsHBox = new HBox();
        final Button skillTree = new Button(SKILLTREE_BUTTON);
        final Button turn = new Button(TURN_BUTTON);
        final Button exit = new Button(EXIT_GAME_BUTTON);
        final TextArea info = new TextArea();

        turn.setOnAction(e -> this.controller.notifyObserver());
        exit.setOnAction(e -> this.askExitGame());
        skillTree.setOnAction(e -> creationMenuDialog());
        info.setFont(LOWER_FONT);
        info.setEditable(false);
        info.setMouseTransparent(true);
        info.setFocusTraversable(false);
        info.prefHeightProperty().bind(this.menu.heightProperty());
        info.prefWidthProperty().bind(this.menu.widthProperty());
        turn.setFocusTraversable(false);
        exit.setFocusTraversable(false);
        skillTree.setFocusTraversable(false);

        buttonsHBox.getChildren().addAll(skillTree, turn, exit);
        buttonsHBox.setSpacing(MENU_SPACING);
        buttonsHBox.setAlignment(Pos.CENTER);
        this.menu.getChildren().clear();
        this.menu.getChildren().addAll(info, buttonsHBox);
        info.setText(this.controller.getPlayerInfo());
    }

    private int calculateMaxHeight() {
        lines = 0;
        this.controller.getPlayerInfo().chars().forEach(c -> {
            if (c == '\n') {
                lines++;
            }
        });
        return lines;
    }

    /**
     * @param controller the controller for this view
     */
    public void setMenuController(final TopSideMenuController controller) {
        if (this.controllerSet) {
            throw new IllegalStateException();
        }
        this.controller = controller;
        this.controllerSet = true;
        this.menu.setMaxHeight(calculateMaxHeight() * LOWER_FONT.getSize() * MULTIPLIER_PER_FONT);
    }

    private void askExitGame() {
        final Button reset = new Button(RESET_BUTTON);
        final Button restart = new Button(RESTART_BUTTON);
        reset.setOnAction(e -> this.controller.resetGame());
        restart.setOnAction(e -> this.controller.restartGame());
        reset.setFont(LOWER_FONT);
        restart.setFont(LOWER_FONT);
        final Alert alert = new Alert(AlertType.NONE);
        final DialogPane dialogPane = alert.getDialogPane();
        final FlowPane flowPane = new FlowPane();
        ((Stage) dialogPane.getScene().getWindow()).getIcons().add(new Image(MENU_ICON));
        flowPane.getChildren().addAll(reset, restart);
        flowPane.setAlignment(Pos.CENTER);
        flowPane.setHgap(FLOW_PANE_H_GAP);
        flowPane.setPrefWidth(FLOW_PANE_WIDTH);
        dialogPane.setContent(flowPane);
        dialogPane.getButtonTypes().add(ButtonType.CANCEL);
        alert.showAndWait();
    }

    /** {@inheritDoc} **/
    @Override
    public void update() {
        this.draw();
    }

    /** {@inheritDoc} **/
    @Override
    protected GridPane dialogContent(final Alert alert) {
        final GridPane gridPane = new GridPane();
        gridPane.setHgap(DIALOG_COLUMNS);
        gridPane.setVgap(controller.getSkillTreeUpgradableAttributesSize());
        IntStream.range(0, controller.getSkillTreeUpgradableAttributesSize()).forEach(i -> {
            final Label nameLabel = new Label(controller.getAttributeName(i));
            final Label costLabel = new Label(controller.getAttributeCostToString(i));
            nameLabel.setFont(LOWER_FONT);
            nameLabel.setTextFill(Color.BLACK);
            final Button button = new Button(GRID_BUTTON_TEXT);
            button.setOnAction(e -> {
                controller.upgradeAttribute(i);
                alert.close();
                creationMenuDialog();
            });
            if (!controller.canUpgradeAttribute(i)) {
                button.setDisable(true);
            }
            gridPane.add(nameLabel, 0, i);
            gridPane.add(costLabel, 1, i);
            gridPane.add(button, 2, i);
        });
        gridPane.getChildren().forEach(
                child -> GridPane.setMargin(child, new Insets(0, GRID_CHILDREN_MARGIN, 0, GRID_CHILDREN_MARGIN)));
        gridPane.setPadding(new Insets(GRID_PADDING, GRID_PADDING, GRID_PADDING, GRID_PADDING));
        return gridPane;
    }

}
