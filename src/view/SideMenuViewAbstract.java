package view;

import controller.BottomSideMenuController;
import controller.SecondaryController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import util.MenuVariables;

public abstract class SideMenuViewAbstract extends MenuVariables implements SecondaryView {

    protected static final int DIALOG_COLUMNS = 3;
    protected static final double GRID_CHILDREN_MARGIN = 30;
    protected static final double GRID_PADDING = 25;
    protected static final double MENU_SPACING = 8;
    private static final double MENU_PADDING = 8;
    private static final String DIALOG_NAME = "Menu";
    
    protected final VBox menu;
    
    /**
     * Constructor.
     */
    public SideMenuViewAbstract() {
        this.menu = new VBox();
        this.menu.setPadding(new Insets(MENU_PADDING));
        this.menu.setSpacing(MENU_SPACING);
        this.menu.setAlignment(Pos.CENTER);
    }
    

    
    protected void creationMenuDialog() {
        final Alert alert = new Alert(AlertType.NONE);
        final DialogPane dialogPane = alert.getDialogPane();
        alert.setTitle(DIALOG_NAME);
        alert.setHeaderText(null);
        dialogPane.getButtonTypes().add(ButtonType.CANCEL);
        dialogPane.setContent(dialogContent(alert));
        ((Stage) alert.getDialogPane().getScene().getWindow()).getIcons().add(new Image(MENU_ICON));
        alert.showAndWait();
    }

    /** {@inheritDoc} **/
    @Override
    public Region get() {
        return new VBox(this.menu);
    }
    
    /** {@inheritDoc} **/
    @Override
    public abstract void update();
    
    protected abstract GridPane dialogContent(final Alert alert);

}
