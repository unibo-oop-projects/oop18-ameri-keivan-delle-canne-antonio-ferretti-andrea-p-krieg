package view;

import controller.SecondaryController;
import javafx.scene.layout.Region;

/**
 * Contains internally a view, that is updated retrieving informations from the
 * controller, which will be based on the actual state of the model.
 */
public abstract class SecondaryViewImpl implements UpdatableView, ViewElement {

    private Region view;

    @Override
    public abstract void update();

    @Override
    public Region get() {
        return this.view;
    }

}
