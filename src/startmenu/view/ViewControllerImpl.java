package startmenu.view;

import java.awt.Dimension;
import java.awt.Toolkit;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import startmenu.controller.MainController;

/**
 * This is the view for the main menu.
 */
public class ViewControllerImpl implements ViewController {

    private static final Dimension SCREENSIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double WIDTH = SCREENSIZE.getWidth() / 1.2;
    private static final double HEIGHT = SCREENSIZE.getHeight() / 1.2;
    private static final Font FONT = Font.font("", FontWeight.BOLD, 36);
    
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
        ImageView title = new ImageView();
        title.setImage(new Image("menu/title.png"));
        return title;
    }
    
    private Parent createContent() {
        Pane root = new Pane();
        root.setPrefSize(WIDTH, HEIGHT);
        
        Rectangle bg = new Rectangle(WIDTH, HEIGHT);
        bg.autosize();
        
        ContentFrame frame = new ContentFrame(createMidContent());
        frame.setTranslateX(WIDTH / 4.2);
        frame.setTranslateY(HEIGHT - HEIGHT / 1.2);
        
        MenuItem startGame = new MenuItem("Start Game");
        startGame.setOnActivate(() -> this.newGame());
        
        MenuItem credits = new MenuItem("Credits");
        credits.setOnActivate(() -> this.credits());
        
        MenuItem exit = new MenuItem("Exit");
        exit.setOnActivate(() -> System.exit(0));
        
        menuBox = new VBox(10, startGame, credits, exit);
        menuBox.setAlignment(Pos.CENTER);
        menuBox.setTranslateX(WIDTH / 2.5);
        menuBox.setTranslateY(HEIGHT / 2);
        
        getMenuItem(0).setActive(true);
        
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
            super(15);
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

    @Override
    public void draw() {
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
        this.stage.centerOnScreen();
        this.stage.setScene(scene);
        this.stage.show();
    }

    @Override
    public void newGame() {
        
    }

    @Override
    public void credits() {

    }

}
