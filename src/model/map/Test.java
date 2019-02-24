package model.map;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import util.Coordinates;
import util.CoordinatesImpl;

public class Test {

    public static void main(String[] args) {
        System.out.println(getCoordinatesRange(new CoordinatesImpl(2, 2), 2).size());
        System.out.println(getCoordinatesRangeSet(new CoordinatesImpl(2, 2), 2).size());

    }
    
    private static List<Coordinates> getCoordinatesRange(final Coordinates cords, final int distance) {
        final List<Coordinates> result = new ArrayList<>();
        for (int i = 1; i <= distance; i++) {
            for (int j = i; j <= distance; j++) {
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
        return result.stream().filter(c -> 12 >= c.getX() && c.getX() >= 0 && 12 >= c.getY() && c.getY() >= 0).collect(Collectors.toList());
    }
    private static Set<Coordinates> getCoordinatesRangeSet(final Coordinates cords, final int distance) {
        final List<Coordinates> result = new ArrayList<>();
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
        return result.stream().filter(c -> 12 >= c.getX() && c.getX() >= 0 && 12 >= c.getY() && c.getY() >= 0).collect(Collectors.toSet());
    }

}
