package gameselectionmenu.view;

import gameselectionmenu.controller.SelectionMenuController;

/**
 * interfaccia view.
 */
public interface SelectionMenuView {
    /**
     * 
     * @param controller the controller of the view
     */
    void setController(SelectionMenuController controller);

    /**
     * Draws the GUI and refresh it depending on the button selected.
     */
    void draw();
}
