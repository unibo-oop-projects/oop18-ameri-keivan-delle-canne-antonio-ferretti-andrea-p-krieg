package sidemenu.top;

import java.awt.Toolkit;
import java.util.LinkedList;
import java.util.List;
import java.util.Map.Entry;

import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.objects.GameObject;
import model.objects.structures.Capital;
import model.objects.structures.City;
import model.objects.unit.Unit;
import model.player.Player;
import model.resources.Resource;

/**
 * The view part of the top side of the side menu.
 */
public class TopSide {

    // TODO SONO IN COMUNE CON BUTTONSIDE -> trovare una soluzione comune
    private static final String TURN_BUTTON = "End turn";
    private static final String SKILLTREE_BUTTON = "Skilltree";
    private static final int DIALOG_COLUMNS = 3;
    private static final int FONT_REDUCER = 70;
    private static final Font FONT = Font.font("", FontWeight.BOLD,
            Toolkit.getDefaultToolkit().getScreenSize().getHeight() / FONT_REDUCER);
    private static final double GRID_CHILDREN_MARGIN = 30;
    private static final double GRID_PADDING = 25;
    private static final double MENU_PADDING = 8;
    private static final double MENU_SPACING = 8;
    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String MENU_ICON = "menu" + SEPARATOR + "window_icon.png";
    private static final String GRID_BUTTON_TEXT = "Create";

    private TopSideController controller;
    private final VBox top = new VBox();
    private final List<Text> info = new LinkedList<>();

    /**
     * Starts the side menu.
     */
    public TopSide() {
        final HBox buttonsHBox = new HBox();
        final Button turn = new Button(TURN_BUTTON);
        turn.setOnAction(e -> this.controller.nextTurn());
        final Button skillTree = new Button(SKILLTREE_BUTTON);
        skillTree.setOnAction(e -> skillTreeDialog());

        this.top.setPadding(new Insets(MENU_PADDING));
        this.top.setSpacing(MENU_SPACING);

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
        buttonsHBox.getChildren().addAll(skillTree, turn);
        this.top.getChildren().addAll(buttonsHBox);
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
     * or his info changed).
     * 
     * @param playerToBeShown the current player playing
     */
    public void update(final Player playerToBeShown) {
        this.draw(playerToBeShown);
    }

    /**
     * @param playerToBeShown the player to be shown info from
     */
    private void draw(final Player playerToBeShown) {
        for (final Entry<Resource, Integer> entryset : this.controller.getResourceInfo().entrySet()) {
            info.add(new Text(entryset.getKey().toString() + ": " + entryset.getValue().toString()));
        }
    }

    private void skillTreeDialog() {
        final Alert alert = new Alert(AlertType.NONE);
        alert.setTitle("Actions Menu");
        alert.setHeaderText(null);
        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getButtonTypes().add(ButtonType.CANCEL);
        dialogPane.setContent(skillTreeDialogContent(alert));
        ((Stage) alert.getDialogPane().getScene().getWindow()).getIcons().add(new Image(MENU_ICON));
        alert.showAndWait();
    }

    private GridPane skillTreeDialogContent(final Alert alert) {
        final GridPane gridPane = new GridPane();
        gridPane.setHgap(DIALOG_COLUMNS);                                // TODO MAGIC NUMBER
        gridPane.setVgap(controller.getRowsNumber());
        controller.getSkillTreeAttributes().forEach(attribute -> {
            final int currentColumns = controller.getSkillTreeAttributes().indexOf(attribute);
            final Label nameLabel = new Label(attribute.getAttributeName());
            final Label costLabel = new Label(attribute.getCostToString());
            nameLabel.setFont(FONT);
            nameLabel.setTextFill(Color.BLACK);
            final Button button = new Button(GRID_BUTTON_TEXT);
            button.setOnAction(e -> {
                controller.upgradeAttribute(attribute);
            });
            if (!controller.hasEnoughResourcesToUpgradeAttribute(attribute)) {
                button.setDisable(true);
            }
            gridPane.add(nameLabel, 0, currentColumns);
            gridPane.add(costLabel, 1, currentColumns);
            gridPane.add(button, 2, currentColumns);
        });
        gridPane.getChildren().forEach(child -> GridPane.setMargin(child, new Insets(0, GRID_CHILDREN_MARGIN, 0, GRID_CHILDREN_MARGIN)));
        gridPane.setPadding(new Insets(GRID_PADDING, GRID_PADDING, GRID_PADDING, GRID_PADDING));
        return gridPane;
    }
}
