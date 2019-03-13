package view;

import javafx.scene.text.Font;

import java.awt.Dimension;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.sun.javafx.tk.Toolkit;

import controller.MainController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import javafx.stage.Stage;
import sidemenu.top.TopSide;
import model.objects.GameObject;
import model.objects.structures.Capital;
import model.objects.structures.City;
import model.objects.unit.Unit;
import sun.font.TextLabel;
import util.Coordinates;
import util.CoordinatesImpl;
import view.map.GameMapBuilder;
import view.map.GameMapBuilderFactory;
import view.map.GameMapBuilderFactoryFromBackground;
import view.map.VariableCasePart;
import view.objects.ImageFactory;
import view.objects.ImageFactoryWithCache;

/**
 * the view of the game MVC.
 */
public class ViewControllerImpl implements ViewController {
    private static final Font FONT = Font.font("", FontWeight.BOLD, 15);
    private static final double CHILDREN_SPACING = 20;
    private static final double DIALOG_BUTTON_SPACING = 5;
    private static final double PADDING = 30;
    private static final int BACKGROUND_SIZE = 50; // to change if resizable
    private static final int BOTTOM_SIZE = 45; // to change if resizable
    private static final int TOP_SIZE = 40; // to change if resizable
    private static final int BORDER_SIZE = 50; // to change if resizable
    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String SIDE_MENU_ALERT_ICON = "menu" + SEPARATOR + "game" + SEPARATOR + "sidemenu" + SEPARATOR
            + "side_icon.png";

    private MainController main;
    private final Stage stage;
    private boolean mainSet;
    private boolean initalized;
    private boolean firstDraw = true;

    private GameMapBuilderFactory gameMapBuilderFactory; // this factory produces map builders at each refresh always
                                                         // starting from the already generated terrain
    private GameMapBuilder gameMapToDraw; // this is a map builder generated at each refresh
    private final VBox bottomSideMenu;
    private Parent playerMenu;
    private Parent selectionMenu;

    /**
     * 
     * @param stage        the stage to set scenes on
     * @param imageFactory generator of objects to put on the view from viewObject's
     *                     id
     */
    public ViewControllerImpl(final Stage stage, final ImageFactory imageFactory) {
        // this.imageFactory = imageFactory;
        this.stage = stage;
        this.bottomSideMenu = new VBox();
    }

    @Override
    public void setMainControler(final MainController main) {
        if (this.mainSet) {
            throw new IllegalStateException();
        }
        this.main = main;
        this.mainSet = true;
    }

    @Override
    public void setSelectionMenu() {
        // TODO Auto-generated method stub
    }

    @Override
    public void setPlayerMenu() {
        // TODO Auto-generated method stub
    }

    @Override
    public void draw() {
        if (!this.initalized) {
            throw new IllegalStateException();
        }
        final BorderPane root = new BorderPane();
        if (!firstDraw) {
            // dimension set in function of the actual scene dimensions
            root.setPrefSize(stage.getScene().getWidth(), stage.getScene().getHeight());
        } else {
            // dimension set in function of the screen
            Rectangle2D primaryScreenBounds = Screen.getPrimary().getVisualBounds();
            stage.setX(primaryScreenBounds.getMinX() / 2);
            stage.setY(primaryScreenBounds.getMinY() / 2);
            stage.setWidth(primaryScreenBounds.getWidth() / 2);
            stage.setHeight(primaryScreenBounds.getHeight() / 2);
            firstDraw = false;
        }
        root.prefHeightProperty().bind(stage.heightProperty());
        root.prefWidthProperty().bind(stage.widthProperty());
        GridPane grid = this.gameMapToDraw.build();

        /**
         * Ameri: aggiunta bordi mappa, DA SISTEMARE in quanto è molto piccolo
         * 
         */
        grid.setBorder(new Border(
                new BorderStroke(Color.BLACK, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));

        grid.prefHeightProperty().bind(grid.heightProperty());
        grid.prefWidthProperty().bind(grid.widthProperty());
        grid.getChildren().forEach(c -> {
            c.setOnMouseClicked(
                    e -> this.main.cellHit(new CoordinatesImpl(GridPane.getColumnIndex(c), GridPane.getRowIndex(c))));
        });

        StackPane side = getSideMenu();
        side.prefHeightProperty().bind(stage.heightProperty());
        side.prefWidthProperty().bind(stage.widthProperty().divide(5));

        root.setCenter(grid);
        root.setLeft(side);
        Scene scene = new Scene(root);
        this.stage.setScene(scene);
        this.stage.show();
    }

    @Override
    public void initializeGameMap(final Map<Coordinates, String> map) {
        this.initalized = true;
        this.gameMapBuilderFactory = new GameMapBuilderFactoryFromBackground(map);
        this.gameMapToDraw = this.gameMapBuilderFactory.get();
    }

    @Override
    public void updateGameMap(final Map<Coordinates, VariableCasePart> map) {
        if (!this.initalized) {
            throw new IllegalStateException();
        }
        this.gameMapToDraw = this.gameMapBuilderFactory.get();
        map.entrySet().stream().forEach(e -> {
            VariableCasePart varCase = e.getValue();
            if (varCase.getBottom().isPresent()) {
                this.gameMapToDraw.setBottom(e.getKey(), varCase.getBottom().get());
            }
            if (varCase.getTop().isPresent()) {
                this.gameMapToDraw.setTop(e.getKey(), varCase.getTop().get());
            }
            if (varCase.getBorder().isPresent()) {
                this.gameMapToDraw.setBorder(e.getKey(), varCase.getBorder().get());
            }

        });
    }

    // in fact takes in input the side menu structure
    // image factory shouldn't be present in this class
    private StackPane getSideMenu() { // in classe a parte
        final StackPane box = new StackPane();
        final BorderPane split = new BorderPane();
        box.getChildren().add(split);
        split.prefHeightProperty().bind(box.heightProperty());
        split.prefWidthProperty().bind(box.widthProperty());
        // From this on it's the top side of the side menu
//        final VBox top = (VBox) this.main.getTopSide();
//        split.setTop(top);
//        top.prefHeightProperty().bind(split.heightProperty().divide(2));
//        top.prefWidthProperty().bind(split.widthProperty());

        VBox top = new VBox();
        Text text = new Text("Name");
        Text player = new Text("Race: \nGold: \nPopulation: \nWood: \n");
        text.setFont(Font.font("Verdana", FontWeight.BOLD, 20));
        player.setFont(Font.font("Verdana", 15));
        split.setTop(top);
        top.getChildren().add(text);
        top.getChildren().add(player);
//        top.getChildren().add(turn);
        top.setBackground(new Background(new BackgroundFill(Color.RED, null, null)));
        top.prefHeightProperty().bind(split.heightProperty().divide(2));
        top.prefWidthProperty().bind(split.widthProperty());
        // End of top side
        split.setBottom(bottomSideMenu);
        bottomSideMenu.prefHeightProperty().bind(split.heightProperty().divide(2));
        bottomSideMenu.prefWidthProperty().bind(split.widthProperty());
        // bottomSideMenu.setBackground(new Background(new BackgroundFill(Color.BLACK,
        // null, null)));
        return box;
    }

    @Override
    public void updateBottomSideMenu(final Optional<GameObject> gameObject) {
        bottomSideMenu.getChildren().clear();
        final TextArea textArea = new TextArea();
        if (!gameObject.isPresent()) {
            textArea.setText("Nothing selected");
        } else {
            textArea.setText(gameObject.get().getDescription());
            if (gameObject.get().hasComplexDescription()) {
                final Button button = new Button("Action"); // FORSE DA METTERE ESTERNO
                final Button buttonPROVA = new Button("INC");

                button.setOnAction(e -> complexDescriptionMenuDialog(gameObject.get()));
                bottomSideMenu.getChildren().add(button);
            }
        }
        textArea.setFont(FONT);
        textArea.setEditable(false);
        textArea.setStyle("-fx-opacity: 2.0;");
        bottomSideMenu.getChildren().add(textArea);
    }

    private void complexDescriptionMenuDialog(final GameObject gameObject) {
        final Alert alert = new Alert(AlertType.NONE);
        alert.setTitle("Actions Menu");
        alert.setHeaderText(null);
        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getButtonTypes().add(ButtonType.CANCEL);
        dialogPane.setContent(complexDescriptionMenuContent(gameObject));
        ((Stage) alert.getDialogPane().getScene().getWindow()).getIcons().add(new Image(SIDE_MENU_ALERT_ICON));
        alert.showAndWait();
    }

    private HBox complexDescriptionMenuContent(final GameObject gameObject) {
        final HBox hBox = new HBox();
        final VBox names = new VBox();
        final VBox costs = new VBox();
        final VBox buttons = new VBox();
        if (gameObject instanceof City || gameObject instanceof Capital) {
            for (int i = 0; i < gameObject.getOwner().get().getSkillTree().getPossibleUnit().size(); i++) {
                final Label nameLabel = new Label(
                        gameObject.getOwner().get().getSkillTree().getPossibleUnit().get(i).getName());
                final Label costLabel = new Label(
                        gameObject.getOwner().get().getSkillTree().getPossibleUnit().get(i).getUnitCostToString());
                nameLabel.setFont(FONT);
                nameLabel.setTextFill(Color.BLACK);
                final Button button = new Button("Create");
                final int unitLevel = i; // TOGLILO
                button.setOnAction(e -> {
                    main.createUnit(unitLevel);
                });
                names.getChildren().add(nameLabel);
                costs.getChildren().add(costLabel);
                buttons.getChildren().add(button);
            }
        }

        names.setPadding(new Insets(PADDING));
        names.setSpacing(CHILDREN_SPACING);
        costs.setPadding(new Insets(PADDING));
        costs.setSpacing(CHILDREN_SPACING);
        buttons.setPadding(new Insets(PADDING));
        buttons.setSpacing(DIALOG_BUTTON_SPACING);  //da SISTEMARE
        hBox.getChildren().addAll(names, costs, buttons);
        return hBox;
    }

}
