package view;

import java.awt.Toolkit;
import java.util.List;
import java.util.Optional;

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

/**
 * AMERI.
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

    private BottomSideMenuController controller;
    private boolean controllerSet;
    private final VBox bottomSideMenu;

    /**
     * constructor.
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

    private void complexDescriptionMenuDialog(final GameObject gameObject) {
        final Alert alert = new Alert(AlertType.NONE);
        alert.setTitle("Actions Menu");
        alert.setHeaderText(null);
        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getButtonTypes().add(ButtonType.CANCEL);
        dialogPane.setContent(complexDescriptionMenuContent(gameObject, alert));
        ((Stage) alert.getDialogPane().getScene().getWindow()).getIcons().add(new Image(MENU_ICON));
        alert.showAndWait();
    }

    private GridPane complexDescriptionMenuContent(final GameObject gameObject, final Alert alert) { // TODO FARE CHE
                                                                                                      // ANZICHE'
                                                                                                      // complex
                                                                                                      // ho altro
        final GridPane gridPane = new GridPane();
        final List<Unit> unitList = controller.getPossibleUnit();
        gridPane.setHgap(DIALOG_COLUMNS);
        gridPane.setVgap(unitList.size());                      //TODO nello skilltree dialog uso un metodo per prendere la grandezza.
        unitList.forEach(unit -> {
            final Label nameLabel = new Label(unit.getName());
            final Label costLabel = new Label(unit.getCostToString());
            nameLabel.setFont(FONT);
            nameLabel.setTextFill(Color.BLACK);
            final Button button = new Button(GRID_BUTTON_TEXT);
            button.setOnAction(e -> {
                controller.createUnit(unitList.indexOf(unit)); // TODO forse da prendere dal controller. Lo uso poi anche dopo.
                alert.close(); // TODO  vedi se si può fare meglio, senza passare alert.
            });
            if (!controller.hasEnoughResourcesToCreate(unit)) {
                button.setDisable(true);
            }
            gridPane.add(nameLabel, 0, unitList.indexOf(unit));
            gridPane.add(costLabel, 1, unitList.indexOf(unit));
            gridPane.add(button, 2, unitList.indexOf(unit));
        });
        gridPane.getChildren().forEach(child -> GridPane.setMargin(child, new Insets(0, GRID_CHILDREN_MARGIN, 0, GRID_CHILDREN_MARGIN)));
        gridPane.setPadding(new Insets(GRID_PADDING, GRID_PADDING, GRID_PADDING, GRID_PADDING));
        return gridPane;
    }

    /** {@inheritDoc} **/
    @Override
    public void update() {
        Optional<GameObject> gameObject = controller.getActualSelection();
        bottomSideMenu.getChildren().clear();
        final TextArea textArea = new TextArea();
        final Button action = new Button(ACTION_BUTTON_TEXT);
        action.setVisible(false);

        if (!gameObject.isPresent()) {
            textArea.setText("Nothing selected"); // TODO FORSE DA METTERE ESTERNO
        } else {
            textArea.setText(gameObject.get().getDescription());
            if (controller.canCreate()) {
                action.setVisible(true);
                action.setOnAction(e -> complexDescriptionMenuDialog(gameObject.get()));
            }
        }
        textArea.setFont(FONT);
        textArea.setEditable(false);
        textArea.setMouseTransparent(true);
        textArea.setFocusTraversable(false);
        textArea.setStyle("-fx-opacity: 2.0;"); //TODO penso inutile
        action.setFocusTraversable(false);
        bottomSideMenu.getChildren().addAll(textArea, action);
        bottomSideMenu.setAlignment(Pos.CENTER);
    }

    /** {@inheritDoc} **/
    @Override
    public Region get() {
        return this.bottomSideMenu;
    }
}
