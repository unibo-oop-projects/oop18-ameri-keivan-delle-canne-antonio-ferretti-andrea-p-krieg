package view;

import java.awt.Toolkit;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

import controller.BottomSideMenuController;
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
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import model.objects.GameObject;
import model.objects.unit.Unit;

/**(DA TOGLIERE L?INTERFACCIA E IMPLEMENTARE SECONDARYVIEW)
 * BottomSideMenuView
 * 
 */
public class BottomSideMenuViewImpl implements BottomSideMenuView {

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

    private static final String ACTION_BUTTON_TEXT = "Create";
    private static final String GRID_BUTTON_TEXT = "Create";
    private static final String DIALOG_NAME = "Creation menu";

    private BottomSideMenuController controller;
    private boolean controllerSet;
    private final VBox bottomSideMenu;

    /**
     * Constructor.
     */
    public BottomSideMenuViewImpl() {
        this.bottomSideMenu = new VBox();
        this.bottomSideMenu.setPadding(new Insets(MENU_PADDING));
        this.bottomSideMenu.setSpacing(MENU_SPACING);

    }

    /** {@inheritDoc} **/
    @Override
    public void setMenuController(final BottomSideMenuController controller) {
        if (this.controllerSet) {
            throw new IllegalStateException();
        }
        this.controller = controller;
        this.controllerSet = true;
    }

    private void creationMenuDialog() {
        final Alert alert = new Alert(AlertType.NONE);
        final DialogPane dialogPane = alert.getDialogPane();
        alert.setTitle(DIALOG_NAME);
        alert.setHeaderText(null);
        dialogPane.getButtonTypes().add(ButtonType.CANCEL);
        dialogPane.setContent(creationMenu(alert));
        ((Stage) alert.getDialogPane().getScene().getWindow()).getIcons().add(new Image(MENU_ICON));
        alert.showAndWait();
    }

    private GridPane creationMenu(final Alert alert) { // TODO FARE CHE
                                                                                                      // ANZICHE'
                                                                                                      // complex
                                                                                                      // ho altro
        final GridPane gridPane = new GridPane();
        gridPane.setHgap(DIALOG_COLUMNS);
        gridPane.setVgap(controller.getNumberOfPossibleUnit());
        IntStream.range(0, controller.getNumberOfPossibleUnit()).forEach(i -> {
            final Label nameLabel = new Label(controller.getUnitName(i));
            final Label costLabel = new Label(controller.getUnitCostToString(i));
            nameLabel.setFont(FONT);
            nameLabel.setTextFill(Color.BLACK);
            final Button button = new Button(GRID_BUTTON_TEXT);
            button.setOnAction(e -> {
                controller.createUnit(i);
                alert.close();
            });
            if (!controller.hasEnoughResourcesToCreate(i)) {
                button.setDisable(true);
            }
            gridPane.add(nameLabel, 0, i);
            gridPane.add(costLabel, 1, i);
            gridPane.add(button, 2, i);
        });
        gridPane.getChildren().forEach(child -> GridPane.setMargin(child, new Insets(0, GRID_CHILDREN_MARGIN, 0, GRID_CHILDREN_MARGIN)));
        gridPane.setPadding(new Insets(GRID_PADDING, GRID_PADDING, GRID_PADDING, GRID_PADDING));
        return gridPane;
    }

    /** {@inheritDoc} **/
    @Override
    public void update() {
        bottomSideMenu.getChildren().clear();
        final TextArea textArea = new TextArea(controller.getActualSelectionName());
        final Button action = new Button(ACTION_BUTTON_TEXT);
        action.setVisible(false);
		if (controller.canCreate()) {
			action.setVisible(true);
			action.setOnAction(e -> creationMenuDialog());
		}
        textArea.setFont(FONT);
        textArea.setEditable(false);
        textArea.setMouseTransparent(true);
        textArea.setFocusTraversable(false);
        action.setFocusTraversable(false);
        bottomSideMenu.getChildren().addAll(textArea, action);
        bottomSideMenu.setAlignment(Pos.CENTER);
    }

    /** {@inheritDoc} **/
    @Override
    public Region get() {
        return new VBox(this.bottomSideMenu);
    }
}
