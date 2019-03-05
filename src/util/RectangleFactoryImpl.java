package util;

import com.google.common.base.Supplier;

public class RectangleFactoryImpl<X> implements RectangleFactory<X> {
    @Override
    public Rectangle<X> getFromElement(int height, int width, Supplier<X> base) {
        return new RectangleImpl<X>(height, width, base);
    }
}
