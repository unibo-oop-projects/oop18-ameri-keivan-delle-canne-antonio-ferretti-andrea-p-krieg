package view;

import java.awt.Toolkit;

/**
 * Contains internally a view, that is updated retrieving informations from the
 * controller, which will be based on the actual state of the model.
 */

public interface SecondaryView extends UpdatableView, ViewElement {
    /**
     * The Height given from the Screen resolution.
     */
    double HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().getHeight();

    /**
     * The reducer for the Font height.
     */
    double HEIGHT_FONT_REDUCER = HEIGHT / 70;
}
