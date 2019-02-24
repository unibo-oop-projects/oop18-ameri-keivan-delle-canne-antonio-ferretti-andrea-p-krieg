package model.buildings;

/**
 * like city, mine, ...
 */
public interface ResourceProducer extends Building {

    /** 
     * @return resource
     */
    int getResource();
}
