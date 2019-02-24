package util;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public interface Coordinates {

    /**
     * @return the abscissa
     */
    int getX();

    /**
     * @return the ordinate
     */
    int getY();

    /**
     * @param c1 first coordinate
     * @param c2 second coordinate
     * @return the distance between the passed coordinates
     */
    static int distance(final Coordinates c1, final Coordinates c2) {
        return (int) Math.max(Math.abs(c1.getX() - c2.getX()), Math.abs(c1.getY() - c2.getY()));
    }

    /**
     * @param c1 first coordinate
     * @param c2 second coordinate
     * @return the sum of the two coordinates
     */
    static Coordinates sum(final Coordinates c1, final Coordinates c2) {
        return new Coordinates() {

            @Override
            public int getY() {
                return c1.getY() + c2.getY();
            }

            @Override
            public int getX() {
                return c1.getX() + c2.getX();
            }
        };
    }

    /**
     * @param c1 first coordinate
     * @param c2 second coordinate
     * @return the first minus the second coordinate
     * @throws IllegalArgumentException if c1 < c2
     */
    static Coordinates subtract(final Coordinates c1, final Coordinates c2) {
        if (c1.getY() < c2.getY() || c1.getX() < c2.getX()) {
            throw new IllegalArgumentException();
        }
        return new Coordinates() {

            @Override
            public int getY() {
                return c1.getY() - c2.getY();
            }

            @Override
            public int getX() {
                return c1.getX() - c2.getX();
            }
        };
    }

    /**
     * 
     * @param cords
     * @param distance
     * @param limitX
     * @param limitY
     * @return the set of coordinates in the given range from cords, excluding cords
     */
    static Set<Coordinates> getCoordinatesRange(final Coordinates cords, final int distance, final int limitX,
            final int limitY) {
        final Set<Coordinates> result = new HashSet<Coordinates>();
        for (int i = 1; i <= distance; i++) {
            for (int j = 1; j <= distance; j++) {
                result.add(new CoordinatesImpl(cords.getX() + j, cords.getY()));
                result.add(new CoordinatesImpl(cords.getX() - j, cords.getY()));
                result.add(new CoordinatesImpl(cords.getX(), cords.getY() - i));
                result.add(new CoordinatesImpl(cords.getX(), cords.getY() + i));
                result.add(new CoordinatesImpl(cords.getX() + j, cords.getY() + i));
                result.add(new CoordinatesImpl(cords.getX() - j, cords.getY() + i));
                result.add(new CoordinatesImpl(cords.getX() + j, cords.getY() - i));
                result.add(new CoordinatesImpl(cords.getX() - j, cords.getY() - i));
            }
        }
        return result.stream().filter(c -> limitX >= c.getX() && c.getX() >= 0 && limitY >= c.getY() && c.getY() >= 0)
                .collect(Collectors.toSet());
    }

}
