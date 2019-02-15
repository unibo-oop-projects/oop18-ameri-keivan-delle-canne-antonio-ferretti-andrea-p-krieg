package model.objects;

import java.util.Optional;

//TODO ferro
/**
 *can be a basic terrain, a city, a resource, if it's a resource and exhausts it bocomes a basic terrain.
 *each terrain produces a different resource.
 */
public interface Terrain extends GameObject {
    /**
     * 
     * @return the quantity of the resource produced if produced
     */
    Optional<Integer> getResourceQuantity();
}
