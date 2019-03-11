package util;

import java.util.Map;

import model.objects.terrains.Terrain;

/**
 * this is a square with in it generic elements instead of points, it's a grid
 * on which each coordiante an associated value.
 * 
 * @param <X> the type of elements in the square
 */
public interface Rectangle<X> {
    /**
     * 
     * @param position
     * @return the element with the specified coordinates
     * @throws IllegalArgumentException if the position is out of range
     */
    public X get(Coordinates position);

    /**
     * 
     * @param position
     * @param element
     * @throws IllegalArgumentException if the position is out of bound
     */
    public void set(Coordinates position, X element);

    /**
     * 
     * @throws IllegalArgumentException if the subrectangle doesn't fit in the
     *                                  passed position
     */
    public void setSubrectangle(Coordinates edgePosition, Rectangle<X> subrectangle);

    /**
     * 
     * @throws IllegalArgumentException if the edges are out of bound
     */
    public Rectangle<X> getSubrectangle(Coordinates edge, int height, int width);

    public int height();

    public int width();

    public Map<Coordinates, X> toMap();
}
