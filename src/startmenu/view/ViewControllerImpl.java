package startmenu.view;

import java.awt.Dimension;
import java.awt.Toolkit;

import javafx.animation.FadeTransition;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import startmenu.controller.MainController;

/**
 * This is the view for the main menu.
 */
public class ViewControllerImpl implements ViewController {

    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final Dimension SCREENSIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double WIDTH = SCREENSIZE.getWidth() / 1.2;
    private static final double HEIGHT = SCREENSIZE.getHeight() / 1.2;
    private static final double SPACING = 15;
    private static final Font FONT = Font.font("", FontWeight.BOLD, 36);
    private static final Font CREDITS_FONT = Font.font("", FontWeight.NORMAL, 20);

    private int currentItem = 0;
    private VBox menuBox;
    private MainController main;
    private final Stage stage;
    private boolean mainSet;

    /**
     * 
     * @param stage the stage to set scenes on
     */
    public ViewControllerImpl(final Stage stage) {
        this.stage = stage;
    }

    /** {@inheritDoc} **/
    @Override
    public void setController(final MainController controller) {
        if (this.mainSet) {
            throw new IllegalStateException();
        }
        this.main = controller;
        this.mainSet = true;
    }

    private static class ContentFrame extends StackPane {
        ContentFrame(final Node content) {
            setAlignment(Pos.CENTER_LEFT);

            getChildren().add(content);
        }
    }

    private Node createMidContent() {
        final ImageView title = new ImageView();
        // TODO this has to be in the controller.
        title.setImage(new Image("menu" + SEPARATOR + "main" + SEPARATOR + "title.png"));

        final FadeTransition fade = new FadeTransition(Duration.seconds(5), title);
        fade.setDelay(Duration.millis(SPACING));
        fade.setFromValue(1);
        fade.setToValue(0.2);
        fade.setAutoReverse(true);
        fade.setCycleCount(FadeTransition.INDEFINITE);
        fade.play();
        return title;
    }

    private Parent createContent() {
        final Pane root = new Pane();
        root.setPrefSize(WIDTH, HEIGHT);

        final ImageView bg = new ImageView("menu" + SEPARATOR + "main" + SEPARATOR + "start_background.jpg");
        bg.fitHeightProperty().bind(root.heightProperty());
        bg.fitWidthProperty().bind(root.widthProperty());

        final ContentFrame frame = new ContentFrame(createMidContent());
        frame.prefHeightProperty().bind(root.heightProperty().divide(1.4));
        frame.prefWidthProperty().bind(root.widthProperty());
        frame.setAlignment(Pos.CENTER);

        final MenuItem startGame = new MenuItem("Start Game");
        startGame.setOnActivate(() -> this.newGame());

        final MenuItem credits = new MenuItem("Credits");
        credits.setOnActivate(() -> this.credits());

        final MenuItem exit = new MenuItem("Exit");
        exit.setOnActivate(() -> System.exit(0));

        final MenuItem mode = new MenuItem("Game Mode");
        mode.setOnActivate(() -> this.chooseGameMode());

        this.menuBox = new VBox(10, startGame, mode, credits, exit);
        this.menuBox.prefHeightProperty().bind(frame.heightProperty().multiply(2));
        this.menuBox.prefWidthProperty().bind(root.widthProperty());
        this.menuBox.setAlignment(Pos.CENTER);

        this.getMenuItem(0).setActive(true);

        root.getChildren().add(bg);
        root.getChildren().add(frame);
        root.getChildren().add(menuBox);
        return root;
    }

    private MenuItem getMenuItem(final int index) {
        return (MenuItem) menuBox.getChildren().get(index);
    }

    private static class MenuItem extends HBox {
        private Text text;
        private Runnable script;

        MenuItem(final String name) {
            super(SPACING);
            setAlignment(Pos.CENTER);

            text = new Text(name);
            text.setFont(FONT);

            getChildren().add(text);
            setActive(false);
        }

        public void setActive(final boolean b) {
            text.setFill(b ? Color.WHITE : Color.GREY);
        }

        public void setOnActivate(final Runnable r) {
            script = r;
        }

        public void activate() {
            if (script != null) {
                script.run();
            }
        }
    }

    /** {@inheritDoc} **/
    @Override
    public void draw() {
        currentItem = 0;
        Scene scene = new Scene(createContent());
        scene.setOnKeyPressed(e -> {
            if (e.getCode().equals(KeyCode.UP)) {
                if (currentItem > 0) {
                    getMenuItem(currentItem).setActive(false);
                    getMenuItem(--currentItem).setActive(true);
                }
            }

            if (e.getCode().equals(KeyCode.DOWN)) {
                if (currentItem < this.menuBox.getChildren().size() - 1) {
                    getMenuItem(currentItem).setActive(false);
                    getMenuItem(++currentItem).setActive(true);
                }
            }

            if (e.getCode().equals(KeyCode.ENTER)) {
                getMenuItem(currentItem).activate();
            }
        });
        this.stage.setScene(scene);
        this.stage.centerOnScreen();
        this.stage.show();
    }

    /** {@inheritDoc} **/
    @Override
    public void newGame() {
        this.main.callGameMenu();
        this.stage.close();
    }

    /** {@inheritDoc} **/
    @Override
    public void chooseGameMode() {
        this.gameModeDialog();
    }

    private void gameModeDialog() {
        final Alert alert = new Alert(AlertType.NONE);
        alert.setTitle("Choose Game Mode");
        alert.setHeaderText(null);
        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getButtonTypes().add(ButtonType.CANCEL);
        dialogPane.setContent(gameModeDialogContent(alert));
        alert.showAndWait();
    }

    private GridPane gameModeDialogContent(final Alert alert) {
        final GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(SPACING);
        main.getGameModes().forEach(mode -> {
            final int col = this.main.getGameModes().indexOf(mode);
            final Label text = new Label(mode.getDescription());
            text.setFont(FONT);
            final Button button = new Button("Choose");
            button.setOnAction(e -> {
                alert.close();
            });
            gridPane.add(text, 0, col);
            gridPane.add(button, 1, col);
        });
        return gridPane;
    }

    /** {@inheritDoc} **/
    @Override
    public void credits() {
        final Scene credScene;
        final FlowPane cred = new FlowPane();
        cred.setPrefSize(WIDTH / 2, WIDTH - HEIGHT);

        final EventHandler<KeyEvent> eh = e -> {
            if (e.getCode().equals(KeyCode.ESCAPE)) {
                this.stage.close();
                this.draw();
            }
        };

        final Button bt = new Button("Press space to go back");
        bt.setOnAction(e -> this.draw());
        bt.setBackground(new Background(new BackgroundFill(Color.BLACK, null, null)));
        bt.setTextFill(Color.WHITE);

//        final Image creditsImage = new Image();

        cred.getChildren().add(bt);
//        cred.getChildren().add(image);
        cred.setBackground(new Background(new BackgroundFill(Color.BLACK, null, null)));

        cred.setOnKeyTyped(eh);

        credScene = new Scene(cred);
        this.stage.setScene(credScene);
        this.stage.centerOnScreen();
        this.stage.show();

    }

    /** {@inheritDoc} **/
    @Override
    public Stage getPrimaryStage() {
        return this.stage;
    }

}
