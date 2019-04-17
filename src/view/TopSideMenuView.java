package view;

import java.util.stream.IntStream;

import controller.TopSideMenuController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;

/**
 * The graphical part of the top side of the side menu.
 */
public class TopSideMenuView extends SideMenuViewAbstract {

    private static final String TURN_BUTTON = "End turn";
    private static final String SKILLTREE_BUTTON = "Skilltree";
    private static final String EXIT_GAME_BUTTON = "Exit";
    private static final String GRID_BUTTON_TEXT = "Unlock";

    private final Button turn = new Button(TURN_BUTTON);
    private final Button exit = new Button(EXIT_GAME_BUTTON);
    private final TextArea info = new TextArea();
    private boolean controllerSet;
    private TopSideMenuController controller;
    /**
     * Starts the side menu.
     */
    public TopSideMenuView() {
        super();
        final HBox buttonsHBox = new HBox();
        final Button skillTree = new Button(SKILLTREE_BUTTON);
        skillTree.setOnAction(e -> creationMenuDialog());
        this.info.setFont(LOWER_FONT);
        this.info.setEditable(false);
        this.info.setFocusTraversable(false);
        this.info.prefHeightProperty().bind(this.menu.heightProperty());
        this.info.prefWidthProperty().bind(this.menu.widthProperty());
        this.turn.setFocusTraversable(false);
        this.exit.setFocusTraversable(false);
        skillTree.setFocusTraversable(false);

        buttonsHBox.getChildren().addAll(skillTree, this.turn, this.exit);
        buttonsHBox.setSpacing(MENU_SPACING);
        buttonsHBox.setAlignment(Pos.CENTER);
        this.menu.getChildren().addAll(this.info, buttonsHBox);
    }
    
    /**
     * Draws the menu with the actual player's info.
     */
    private void draw() {
        info.setText(this.controller.getPlayerInfo());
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
    }

    /** {@inheritDoc} **/
    @Override
    public void update() {
        this.draw();
    }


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
