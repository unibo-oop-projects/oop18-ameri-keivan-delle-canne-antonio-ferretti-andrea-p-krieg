package sidemenu.bottom;

import java.util.List;
import java.util.Optional;

import controller.MainController;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import model.objects.GameObject;
import model.objects.structures.Capital;
import model.objects.structures.City;
import model.objects.unit.Unit;

/**
 * AMERI.
 * 
 */
public class BottomSideMenuViewImpl implements BottomSideMenuView {

    private static final Font FONT = Font.font("", FontWeight.BOLD, 15);
    private static final double CHILDREN_SPACING = 20;
    private static final double DIALOG_BUTTON_SPACING = 9;
    private static final double PADDING = 30;

    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String MENU_ICON = "menu" + SEPARATOR + "window_icon.png";

    private BottomSideMenuController controller;
    private final VBox bottomSideMenu;
    private boolean controllerSet;

    /**
     * constructor.
     */
    public BottomSideMenuViewImpl() {
        this.bottomSideMenu = new VBox();
    }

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
        dialogPane.setContent(complexDescriptionMenuContent(gameObject));
        ((Stage) alert.getDialogPane().getScene().getWindow()).getIcons().add(new Image(MENU_ICON));
        alert.showAndWait();
    }

    private HBox complexDescriptionMenuContent(final GameObject gameObject) {
        final HBox hBox = new HBox();
        final VBox names = new VBox();
        final VBox costs = new VBox();
        final VBox buttons = new VBox();
        if (gameObject instanceof City || gameObject instanceof Capital) {
            final List<Unit> unitList = gameObject.getOwner().get().getSkillTree().getPossibleUnit();   //forse da prendere dal controller
            unitList.forEach(unit -> {
                final Label nameLabel = new Label(unit.getName());
                final Label costLabel = new Label(unit.getUnitCostToString());
                nameLabel.setFont(FONT);
                nameLabel.setTextFill(Color.BLACK);
                final Button button = new Button("Create");
                button.setOnAction(e -> {
                    controller.createUnit(unitList.indexOf(unit));  // forse da prendere dal controller
                });
                names.getChildren().add(nameLabel);
                costs.getChildren().add(costLabel);
                buttons.getChildren().add(button);
            });

        }

        names.setPadding(new Insets(PADDING));
        names.setSpacing(CHILDREN_SPACING);
        costs.setPadding(new Insets(PADDING));
        costs.setSpacing(CHILDREN_SPACING);
        buttons.setPadding(new Insets(PADDING));
        buttons.setSpacing(DIALOG_BUTTON_SPACING); // da SISTEMARE
        hBox.getChildren().addAll(names, costs, buttons);
        return hBox;
    }

    @Override
    public void update() {
        Optional<GameObject> gameObject = controller.getActualSelection();
        bottomSideMenu.getChildren().clear();
        final TextArea textArea = new TextArea();
        if (!gameObject.isPresent()) {
            textArea.setText("Nothing selected");
        } else {
            textArea.setText(gameObject.get().getDescription());
            if (gameObject.get().hasComplexDescription()) {
                final Button button = new Button("Action"); // FORSE DA METTERE ESTERNO

                button.setOnAction(e -> complexDescriptionMenuDialog(gameObject.get()));
                bottomSideMenu.getChildren().add(button);
            }
        }
        textArea.setFont(FONT);
        textArea.setEditable(false);
        textArea.setStyle("-fx-opacity: 2.0;");
        bottomSideMenu.getChildren().add(textArea);
    }

    @Override
    public Region get() {
        // TODO Auto-generated method stub
        return null;
    }
}
