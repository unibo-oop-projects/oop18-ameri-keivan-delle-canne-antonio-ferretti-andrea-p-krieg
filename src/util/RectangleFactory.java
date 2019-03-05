package util;

import com.google.common.base.Supplier;

public interface RectangleFactory<X> {
    public Rectangle<X> getFromElement(int height, int width, Supplier<X> base);
}
