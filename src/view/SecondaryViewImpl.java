package view;

import controller.SecondaryController;
import javafx.scene.layout.Region;

/**
 * Contains internally a view, that is updated retrieving informations from the
 * controller, which will be based on the actual state of the model.
 */
public abstract class SecondaryViewImpl implements UpdatableView, ViewElement {

    private final SecondaryController controller;
    private Region view;

    /**
     * @param controller the controller of this view
     */
    public SecondaryViewImpl(final SecondaryController controller) {
        this.controller = controller;
    }

    @Override
    public abstract void update();

    @Override
    public Region get() {
        return this.view;
    }

}
