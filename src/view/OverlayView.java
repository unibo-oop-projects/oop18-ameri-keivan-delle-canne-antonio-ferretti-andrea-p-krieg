package view;

import controller.OverlayViewController;
import javafx.scene.control.Alert;

public class OverlayView {

    private OverlayViewController controller;
    private Alert alert;

    public void setController(final OverlayViewController cont) {
        this.controller = cont;
    }
    
    public void endGameDialog() {
        alert.setTitle("Congratulations!");
        alert.setContentText(this.controller.getText());
        alert.showAndWait();
    }
}
