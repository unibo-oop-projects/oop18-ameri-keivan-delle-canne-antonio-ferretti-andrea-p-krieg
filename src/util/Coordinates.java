package util;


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
        return (int) Math.sqrt(Math.pow(c1.getX() - c2.getX(), 2) + Math.pow(c1.getY() - c2.getY(), 2));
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

}
