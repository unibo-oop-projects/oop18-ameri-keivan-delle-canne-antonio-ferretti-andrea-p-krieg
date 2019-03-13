package util;

import java.util.function.Function;

public interface RectangleFactory<X> {
    Rectangle<X> getFromElement(int height, int width, Function<Coordinates, X> base);
}
