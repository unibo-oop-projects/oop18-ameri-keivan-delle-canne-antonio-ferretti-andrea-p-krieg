package view;

import javafx.scene.text.Font;
import java.util.Map;
import controller.MainController;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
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
    private static final int BACKGROUND_SIZE = 50; // to change if resizable
    private static final int BOTTOM_SIZE = 45; // to change if resizable
    private static final int TOP_SIZE = 40; // to change if resizable
    private static final int BORDER_SIZE = 50; // to change if resizable

    private MainController main;
    private final Stage stage;
    private boolean mainSet;
    private boolean initalized;

    private GameMapBuilderFactory gameMapBuilderFactory; // this factory produces map builders at each refresh always
                                                         // starting from the already generated terrain
    private GameMapBuilder gameMapToDraw; // this is a map builder generated at each refresh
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

    // TODO fix resizing, touch doesn't correspond to image
    @Override
    public void draw() {
        if (!this.initalized) {
            throw new IllegalStateException();
        }
        final BorderPane root = new BorderPane();
        Scene scene = new Scene(root);

        GridPane grid = this.gameMapToDraw.build();
        grid.getChildren().forEach(c -> {
            c.setOnMouseClicked(
                    e -> this.main.cellHit(new CoordinatesImpl(GridPane.getColumnIndex(c), GridPane.getRowIndex(c))));
        });

        root.setCenter(grid);
        root.setLeft(getSideMenu());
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
    private Parent getSideMenu() { // in classe a parte
//        final BorderPane sideMenuPanel = new BorderPane();
//        Scene scene = new Scene(sideMenuPanel);
//        sideMenuPanel.setBottom(textArea);
//textArea.setText("PROVA        vciao ");
//textArea.setEditable(false);
//        this.stage.setScene(scene);
        final ImageFactory imageFactory = new ImageFactoryWithCache();
        final StackPane box = new StackPane();
        final ImageView pane = new ImageView();
        final Pane split = new Pane();
        final Button turn = new Button("End turn");
        turn.setOnAction(e -> this.main.nextTurn());
        pane.setImage(imageFactory.getImageFromRelativePath("sprites/selection/attack_selection.png"));
        pane.setFitHeight(BOTTOM_SIZE * 10);
        pane.setFitWidth(BOTTOM_SIZE * 4);
        box.getChildren().add(pane);
        box.getChildren().add(split);
        // From this on it's the top side of the side menu
        VBox top = new VBox();
        Text text = new Text("Name");
        Text player = new Text("Race: \nGold: \nPopulation: \nWood: \n");
        text.setFont(Font.font("Verdana", FontWeight.BOLD, 36));
        player.setFont(Font.font("Verdana", 20));
        player.setTranslateX(-40);
        player.setTranslateY(100);
        split.getChildren().add(top);
        top.getChildren().add(text);
        top.getChildren().add(player);
        top.getChildren().add(turn);
        top.setAlignment(Pos.TOP_CENTER);
        top.setPrefHeight(box.getHeight() / 2);
        top.setBackground(new Background(new BackgroundFill(Color.RED, null, null)));
        top.prefHeightProperty().bind(box.heightProperty().divide(2));
        top.prefWidthProperty().bind(box.widthProperty());

        // End of top side
        return box;
    }
}
