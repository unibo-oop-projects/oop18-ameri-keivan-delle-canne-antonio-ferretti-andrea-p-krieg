package model.objects;

/**
 * 
 * stuff to build on terrains.
 */
public interface Structure extends GameObject {

    /**
     * @param terrain the terrain on wich to build the structure
     * @return wheter the structure can be built on the passed terrain
     */
    boolean canBeBuilt(Terrain terrain);
}
