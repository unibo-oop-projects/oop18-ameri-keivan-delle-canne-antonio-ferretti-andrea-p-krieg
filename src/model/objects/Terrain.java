package model.objects;

//TODO ferro
/**
 * A terrain can have on it a structure or nothing. Each terrain has a specific
 * structure that can be built on it. In some terrains structures can't be
 * built, in this case the terrain doesn't have an associated structure
 */
public interface Terrain extends GameObject {

    /**
     * @return whether the associated structure is on the terrain
     * @param pg the pg that tries to step on the terrain
     */
    boolean canStep(Pg pg);

}
