package view;

import java.awt.Toolkit;
import java.util.stream.IntStream;

import controller.TopSideMenuController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontSmoothingType;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * The graphical part of the top side of the side menu.
 */
public class TopSideMenuView implements SecondaryView {

    // TODO SONO IN COMUNE CON BUTTONSIDE -> trovare una soluzione comune
    private static final String TURN_BUTTON = "End turn";
    private static final String SKILLTREE_BUTTON = "Skilltree";
    private static final String EXIT_GAME_BUTTON = "Exit";
    private static final int DIALOG_COLUMNS = 3;
    private static final int FONT_REDUCER = 70;
    private static final Font FONT = Font.font("", FontWeight.BOLD,
            Toolkit.getDefaultToolkit().getScreenSize().getHeight() / FONT_REDUCER);
    private static final double GRID_CHILDREN_MARGIN = 30;
    private static final double GRID_PADDING = 25;
    private static final double MENU_PADDING = 8;
    private static final double MENU_SPACING = 8;
    private static final double MULTIPLIER_PER_FONT = 3;
    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String MENU_ICON = "menu" + SEPARATOR + "window_icon.png";

    private static final String DIALOG_TITLE = "Skilltree Menu";
    private static final String GRID_BUTTON_TEXT = "Unlock";

    private TopSideMenuController controller;
    private final VBox top = new VBox();
    private final Button turn = new Button(TURN_BUTTON);
    private final Button exit = new Button(EXIT_GAME_BUTTON);
    // TODO: try with a Text field
    private final TextArea info = new TextArea();
    private boolean controllerSet;
    private int lines = 0;

    /**
     * Starts the side menu.
     */
    public TopSideMenuView() {
        final HBox buttonsHBox = new HBox();
        final Button skillTree = new Button(SKILLTREE_BUTTON);
        skillTree.setOnAction(e -> skillTreeDialog());
        this.top.setPadding(new Insets(MENU_PADDING));
        this.top.setSpacing(MENU_SPACING);
        this.top.setAlignment(Pos.CENTER);

        this.info.setFont(FONT);
        this.info.autosize();
        this.info.setEditable(false);
        this.info.setMouseTransparent(true);
        this.info.setFocusTraversable(false);
        this.info.prefHeightProperty().bind(this.top.heightProperty());
        this.info.prefWidthProperty().bind(this.top.widthProperty());
        this.turn.setFocusTraversable(false);
        this.exit.setFocusTraversable(false);
        skillTree.setFocusTraversable(false);

        buttonsHBox.getChildren().addAll(skillTree, this.turn, this.exit);
        buttonsHBox.setSpacing(MENU_SPACING);
        buttonsHBox.setAlignment(Pos.CENTER);
        this.top.getChildren().addAll(this.info, buttonsHBox);
    }

    private int calculateMaxHeight() {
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
        this.turn.setOnAction(e -> this.controller.notifyObserver());
        this.exit.setOnAction(e -> this.controller.exitGame());
        this.top.setMaxHeight(calculateMaxHeight() * FONT.getSize() * MULTIPLIER_PER_FONT);
    }

    /** {@inheritDoc} **/
    @Override
    public void update() {
        this.draw();
    }

    /**
     * Draws the menu with the actual player's info.
     */
    private void draw() {
        info.setText(this.controller.getPlayerInfo());
    }

    /** {@inheritDoc} **/
    @Override
    public Region get() {
        return new VBox(this.top);
    }

    private void skillTreeDialog() {
        final Alert alert = new Alert(AlertType.NONE);
        final DialogPane dialogPane = alert.getDialogPane();
        alert.setTitle(DIALOG_TITLE);
        alert.setHeaderText(null);
        dialogPane.getButtonTypes().add(ButtonType.CANCEL);
        dialogPane.setContent(skillTreeDialogContent(alert));
        ((Stage) alert.getDialogPane().getScene().getWindow()).getIcons().add(new Image(MENU_ICON));
        alert.showAndWait();
    }

    private GridPane skillTreeDialogContent(final Alert alert) {
        final GridPane gridPane = new GridPane();
        gridPane.setHgap(DIALOG_COLUMNS);
        gridPane.setVgap(controller.getSkillTreeUpgradableAttributesSize());
        IntStream.range(0, controller.getSkillTreeUpgradableAttributesSize()).forEach(i -> {
            final Label nameLabel = new Label(controller.getAttributeName(i));
            final Label costLabel = new Label(controller.getAttributeCostToString(i));
            nameLabel.setFont(FONT);
            nameLabel.setTextFill(Color.BLACK);
            final Button button = new Button(GRID_BUTTON_TEXT);
            button.setOnAction(e -> {
                controller.upgradeAttribute(i);
                alert.close();
                skillTreeDialog();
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
