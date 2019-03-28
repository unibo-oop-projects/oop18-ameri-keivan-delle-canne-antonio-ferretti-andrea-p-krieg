package model;

import java.util.Map;
import java.util.Optional;

import model.resources.Resource;

/**
 * AMERI. interfaccia che viene usata per gestire i costi, in quanto avevo
 * stessi metodi in classi differenti; Un costo è una mappa di rosorse e
 * integer.
 *
 */
public interface Cost {

    /**
     * @return una mappa di risorse e integer.
     */
    Optional<Map<Resource, Integer>> getCost();

    /**
     * @return the cost in string.
     */
    String toString();
}
