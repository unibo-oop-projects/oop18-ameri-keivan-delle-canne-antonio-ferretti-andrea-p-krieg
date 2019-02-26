package view;

import java.util.Map;
import controller.MainController;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import util.Coordinates;
import util.CoordinatesImpl;
import view.objects.ImageFactory;

/**
 * the view of the game MVC.
 */
public class ViewControllerImpl implements ViewController {
    private static final int TOP_SIZE = 40; // to change if resizable
    private static final int BOTTOM_SIZE = 50; // to change if resizable
    private static final int BORDER_SIZE = 50; // to change if resizable

    private MainController main;
    private final Stage stage;
    private final ImageFactory imageFactory;
    private boolean mainSet;
    private BorderPane mainLayout;

    private Map<Coordinates, Case> map;
    private GameMap gameMap;
    private Parent playerMenu;
    private Parent selectionMenu;

    /**
     * 
     * @param stage           the stage to set scenes on
     * @param imageFactory generator of objects to put on the view from
     *                        viewObject's id
     */
    public ViewControllerImpl(final Stage stage, final ImageFactory imageFactory) {
        this.stage = stage;
        this.imageFactory = imageFactory;
    }

    @Override
    public void setMainControler(final MainController main) {
        if (this.mainSet) {
            throw new IllegalStateException();
        }
        this.main = main;
        this.mainSet = true;
    }

    // forse creare un oggetto Game View i cui getters sono i due metodi privati
    // usati che gettano: il side menu e la grid, builder
    // TODO ottimizzare performance(bottleneck)
    @Override
    public void selectGameMap(final Map<Coordinates, Case> map) {
        this.map = map;

    }

    // TODO refactor
    private Parent getMap() { // in classe a parte
        int size = (int) Math.sqrt(map.size());
        GridPane grid = new GridPane();

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                final int x = i;
                final int y = j;
                Coordinates cords = new CoordinatesImpl(x, y);
                StackPane cell = new StackPane();
                
                ImageView bottom = new ImageView();
                bottom.setImage(this.imageFactory.getImageFromRelativePath(map.get(cords).getBottomLayer()));
                setBottomElementDimensions(bottom);
                bottom.setOnMouseClicked(e -> {
                    main.cellHit(cords);
                });

                cell.getChildren().add(bottom);

                if (map.get(cords).getTopLayer().isPresent()) {
                    ImageView top = new ImageView();
                    top.setImage(this.imageFactory.getImageFromRelativePath(map.get(cords).getTopLayer().get()));
                    setTopElementDimensions(top);
                    top.setMouseTransparent(true);
                    cell.getChildren().add(top);
                }

                if (map.get(cords).getBorder().isPresent()) {
                    ImageView border = new ImageView();
                    border.setImage(this.imageFactory.getImageFromRelativePath(map.get(cords).getBorder().get()));
                    setBorderElementDimensions(border);
                    border.setMouseTransparent(true);
                    cell.getChildren().add(border);
                }

                grid.add(cell, x, y);
            }
        }
        return grid;
    }

    // TODO rework the following dimension setters or in general the setting of
    // dimensions

    private void setBorderElementDimensions(final ImageView image) {
        image.setFitHeight(BORDER_SIZE);
        image.setFitWidth(BORDER_SIZE);
    }

    private void setTopElementDimensions(final ImageView image) {
        image.setFitHeight(TOP_SIZE);
        image.setFitWidth(TOP_SIZE);
    }

    private void setBottomElementDimensions(final ImageView image) {
        image.setFitHeight(BOTTOM_SIZE);
        image.setFitWidth(BOTTOM_SIZE);
    }

    // in fact takes in input the side menu structure
    private Parent getSideMenu() { // in classe a parte
        final StackPane box = new StackPane();
        final ImageView pane = new ImageView();
        final TextArea textArea = new TextArea();
//        final BorderPane sideMenuPanel = new BorderPane();
//        Scene scene = new Scene(sideMenuPanel);
//        sideMenuPanel.setBottom(textArea);
//textArea.setText("PROVA        vciao ");
//textArea.setEditable(false);
//        this.stage.setScene(scene);
        pane.setImage(this.imageFactory.getImageFromRelativePath("sprites/selection/side_menu(temporaneo).png"));
        pane.setFitHeight(BOTTOM_SIZE * 15);
        pane.setFitWidth(BOTTOM_SIZE * 4);
        box.getChildren().add(pane);
        return box;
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
        final BorderPane root = new BorderPane();
        Scene scene = new Scene(root);
        root.setCenter(getMap());
        root.setLeft(getSideMenu());
        this.stage.setScene(scene);
        this.stage.show();
    }

}
