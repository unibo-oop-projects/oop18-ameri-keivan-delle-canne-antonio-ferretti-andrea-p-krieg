package util;

import java.util.HashMap;
import java.util.Map;

import com.google.common.base.Supplier;


public class RectangleImpl<X> implements Rectangle<X> {

    private final Map<Coordinates, X> grid;
    private final int height;
    private final int width;

    public RectangleImpl(int height, int width, Supplier<X> base) {
        this.grid = new HashMap<>();
        this.height = height;
        this.width = width;
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                this.grid.put(new CoordinatesImpl(i, j), base.get());
            }
        }
    }

    private boolean coordiantesOutOfRange(Coordinates position) {
        if (position.getX() >= width || position.getX() < 0 || position.getY() >= height || position.getY() < 0) {
            return true;
        }
        return false;
    }

    @Override
    public X get(Coordinates position) {
        if (coordiantesOutOfRange(position)) {
            throw new IllegalArgumentException();
        }
        return this.grid.get(position);
    }

    @Override
    public void set(Coordinates position, X element) {
        if (coordiantesOutOfRange(position)) {
            throw new IllegalArgumentException();
        }
        this.grid.put(position, element);
    }

    @Override
    public void setSubrectangle(final Coordinates edgePosition, final Rectangle<X> subrectangle) {
        if (coordiantesOutOfRange(edgePosition) || coordiantesOutOfRange(new CoordinatesImpl(edgePosition.getX() + subrectangle.width(), edgePosition.getY() + subrectangle.height()))) {
            throw new IllegalArgumentException();
        }
        subrectangle.toMap().entrySet().forEach(e -> this.grid.put(e.getKey(), e.getValue()));
    }

    @Override
    public int height() {
        return this.height;
    }

    @Override
    public int width() {
        return this.width;
    }

    @Override
    public Map<Coordinates, X> toMap() {
        return new HashMap<>(this.grid);
    }

}
