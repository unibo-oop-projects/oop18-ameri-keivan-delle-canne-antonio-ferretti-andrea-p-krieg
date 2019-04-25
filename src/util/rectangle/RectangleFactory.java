package util.rectangle;

import java.util.function.Function;

import util.Coordinates;

public interface RectangleFactory<X> {
    Rectangle<X> getFromElement(int height, int width, Function<Coordinates, X> base);
}
