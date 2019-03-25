package sidemenu.bottom;

import java.awt.Toolkit;
import java.util.List;
import java.util.Optional;

import controller.MainController;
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

    private static final int FONT_REDUCER = 70;
    private static final Font FONT = Font.font("", FontWeight.BOLD,
            Toolkit.getDefaultToolkit().getScreenSize().getHeight() / FONT_REDUCER);
    private static final double CHILDREN_SPACING = 20;
    private static final double DIALOG_BUTTON_SPACING = 9;
    private static final double DIALOG_PADDING = 30;
    private static final double MENU_PADDING = 8;

    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String MENU_ICON = "menu" + SEPARATOR + "window_icon.png";

    private BottomSideMenuController controller;
    private boolean controllerSet;
    private final VBox bottomSideMenu;

    /**
     * constructor.
     */
    public BottomSideMenuViewImpl() {
        this.bottomSideMenu = new VBox();
        this.bottomSideMenu.setPadding(new Insets(MENU_PADDING));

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
        dialogPane.setContent(complexDescriptionMenuContent(gameObject, alert));
        ((Stage) alert.getDialogPane().getScene().getWindow()).getIcons().add(new Image(MENU_ICON));
        alert.showAndWait();
    }

    private HBox complexDescriptionMenuContent(final GameObject gameObject, final Alert alert) { //GUARDA MENUITEM
        final HBox hBox = new HBox();
        final VBox names = new VBox();
        final VBox costs = new VBox();
        final VBox buttons = new VBox();
        if (gameObject instanceof City || gameObject instanceof Capital) {
            final List<Unit> unitList = controller.getPossibleUnit();
            unitList.forEach(unit -> {
                final Label nameLabel = new Label(unit.getName());
                final Label costLabel = new Label(unit.getUnitCostToString());
                nameLabel.setFont(FONT);
                nameLabel.setTextFill(Color.BLACK);
                final Button button = new Button("Create"); // ESTERNO
                button.setOnAction(e -> {
                    controller.createUnit(unitList.indexOf(unit)); // forse da prendere dal controller
                    alert.close(); // vedi se si può fare meglio, senza passare alert.
                });
                names.getChildren().add(nameLabel);
                costs.getChildren().add(costLabel);
                buttons.getChildren().add(button);
            });

        }

        names.setPadding(new Insets(DIALOG_PADDING));
        names.setSpacing(CHILDREN_SPACING);
        costs.setPadding(new Insets(DIALOG_PADDING));
        costs.setSpacing(CHILDREN_SPACING);
        buttons.setPadding(new Insets(DIALOG_PADDING));
        buttons.setSpacing(DIALOG_BUTTON_SPACING); // da SISTEMARE
        hBox.getChildren().addAll(names, costs, buttons);
        return hBox;
    }

    @Override
    public void update() {
        Optional<GameObject> gameObject = controller.getActualSelection();
        bottomSideMenu.getChildren().clear();
        final TextArea textArea = new TextArea();
        final Button create = new Button("Create");// FORSE DA METTERE ESTERNO
        create.setVisible(false);

        if (!gameObject.isPresent()) {
            textArea.setText("Nothing selected");// FORSE DA METTERE ESTERNO
        } else {
            textArea.setText(gameObject.get().getDescription());
            if (controller.canCreate()) {
                create.setVisible(true);
                create.setOnAction(e -> complexDescriptionMenuDialog(gameObject.get()));
            }
        }
        textArea.setFont(FONT);
        textArea.setEditable(false);
        textArea.setStyle("-fx-opacity: 2.0;");
        bottomSideMenu.getChildren().addAll(textArea, create);
        bottomSideMenu.setAlignment(Pos.CENTER);
    }

    @Override
    public Region get() {
        return this.bottomSideMenu;
    }
}
