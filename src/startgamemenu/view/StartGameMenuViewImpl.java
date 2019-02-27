package startgamemenu.view;

import java.awt.Dimension;
import java.awt.Toolkit;

import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import startgamemenu.controller.StartGameMenuController;
import startmenu.controller.MainController;

public class StartGameMenuViewImpl implements StartGameMenuView {

    private static final Dimension SCREENSIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double WIDTH = SCREENSIZE.getWidth() / 1.2;
    private static final double HEIGHT = SCREENSIZE.getHeight() / 1.2;
    private static final double SPACING = 15;
    private static final Font FONT = Font.font("", FontWeight.BOLD, 36);

    private int currentItem;
    private VBox menuBox;
    private StartGameMenuController controller;
    private final Stage stage;
    private boolean mainSet;

    /**
     * 
     * @param stage the stage to set scenes on
     */
    public StartGameMenuViewImpl(final Stage stage) {
        this.stage = stage;
        this.mainSet = false;
        this.currentItem = 0;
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

    }

    @Override
    public void newGame() {
        // TODO Auto-generated method stub
        
    }

}
