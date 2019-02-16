package view;

/**
 *a case of the map description.
 */
public interface CaseBuilder {

    /**
     * builds the case.
     * @return the case
     */
    Case build();

    /**
     * can only be called once.
     * @param path
     */
    void setTopLayer(String path);

    /**
     * can only be called once.
     * @param path
     */
    void setBorder(String path);

}
