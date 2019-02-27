package view.map;

import javafx.scene.layout.StackPane;

/**
 * a case of the map description.
 * package protected.
 */
interface CaseBuilder {

    /**
     * builds the case.
     * 
     * @return the case
     */
    StackPane get();

    /**
     * can only be called once.
     * 
     * @param path
     */
    CaseBuilder setTopLayer(String path);

    /**
     * can only be called once.
     * 
     * @param path
     */
    CaseBuilder setBottomLayer(String path);

    /**
     * can only be called once.
     * 
     * @param path
     */
    CaseBuilder setBorder(String path);

}
