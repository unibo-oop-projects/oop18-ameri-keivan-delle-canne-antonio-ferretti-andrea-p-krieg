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
}
