package startgamemenu.view;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.LinkedList;
import java.util.List;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import startgamemenu.controller.StartGameMenuController;

/**
 * implementazione view.
 *
 */
public class StartGameMenuViewImpl implements StartGameMenuView {

    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String BACKGROUND = "sprites" + SEPARATOR + "selection" + SEPARATOR + "background_menu.png";
    private static final String SELECTION_FIRST_TEXT = "Player name: ";
    private static final String SELECTION_SECOND_TEXT = "Select race: ";
    private static final String SLIDER_FIRST_TEXT = "Select the number of players: ";
    private static final String SLIDER_SECOND_TEXT = "Players: ";
    private static final Font FONT = Font.font("", FontWeight.BOLD, 24);
    private static final Dimension SCREENSIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double WIDTH = SCREENSIZE.getWidth() / 1.2;
    private static final double HEIGHT = SCREENSIZE.getHeight() / 1.2;
    private static final double SPACING = 15;
    private static final int CHILDREN_SPACE = 10;

    private StartGameMenuController controller;
    private final Stage stage;
    private final List<VBox> playersList;
    private boolean mainSet; // SERVEEE???

    /**
     * @param stage the stage to set scenes on
     */
    public StartGameMenuViewImpl(final Stage stage) {
        this.stage = stage;
        this.mainSet = false;
        this.playersList = new LinkedList<>();
    }

    @Override
    public void setController(final StartGameMenuController controller) {
        if (this.mainSet) {
            throw new IllegalStateException();
        }
        this.mainSet = true;
        this.controller = controller;
    }

    @Override
    public void draw() {
        final Scene scene = new Scene(this.createContent());

        this.stage.setScene(scene);
        this.stage.centerOnScreen();
        this.stage.show();
    }

    private Parent createContent() {
        final Pane root = new Pane();
        root.setPrefSize(WIDTH, HEIGHT);

        final ImageView bg = new ImageView(BACKGROUND);
        bg.fitHeightProperty().bind(root.heightProperty());
        bg.fitWidthProperty().bind(root.widthProperty());

        final VBox box = new VBox(SPACING, createSlider(), createPlayers());
        box.prefWidthProperty().bind(root.widthProperty());
        box.setAlignment(Pos.TOP_CENTER);

        root.getChildren().add(bg);
        root.getChildren().add(box);
        return root;

    }

    private VBox createSlider() {
        // create a VBox
        final VBox root = new VBox();
        // create label
        Label firstLabel = new Label(SLIDER_FIRST_TEXT);
        Label secondLabel = new Label(SLIDER_SECOND_TEXT + controller.getInitialPlayers());
        firstLabel.setFont(FONT);
        secondLabel.setFont(FONT);

        // set the color of the texts
        firstLabel.setTextFill(Color.BLACK);
        secondLabel.setTextFill(Color.BLACK);

        // create slider
        final Slider slider = new Slider(controller.getMinimumPlayers(), controller.getMaximumPlayers(),
                controller.getInitialPlayers());

        // enable TickLabels and Tick Marks
        slider.setShowTickLabels(true); // enable numbers under ticks
        slider.setShowTickMarks(true); // show ticks
        slider.setSnapToTicks(true); // without intermediate values
        slider.setMajorTickUnit(1);
        slider.setMinorTickCount(0);

        slider.valueProperty().addListener((obs, oldVal, newVal) -> {
            secondLabel.setText(SLIDER_SECOND_TEXT + Math.round(newVal.doubleValue()));
            controller.setCurrentPlayers((int) Math.round(newVal.doubleValue()));
        });

        root.setPadding(new Insets(20));
        root.setSpacing(CHILDREN_SPACE);
        root.getChildren().addAll(firstLabel, slider, secondLabel);

        return root;
    }

    private VBox createPlayers() {
        // create a VBox
        final VBox root = new VBox();
        // create label
        Label firstLabel = new Label(SELECTION_FIRST_TEXT);
        Label secondLabel = new Label(SELECTION_SECOND_TEXT);
        firstLabel.setFont(FONT);
        secondLabel.setFont(FONT);
        // set the color of the texts
        firstLabel.setTextFill(Color.BLACK);
        secondLabel.setTextFill(Color.BLACK);

        final TextField textField = new TextField();
        final ComboBox<String> comboBox = new ComboBox<>();

        root.setPadding(new Insets(20));
        root.setSpacing(CHILDREN_SPACE);
        root.getChildren().addAll(firstLabel, textField, secondLabel, comboBox);

        return root;
    }

    @Override
    public void newGame() {

    }

}
