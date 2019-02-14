package application;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class test {

    public static void main(String[] args) {
        System.out.println(getSpacedFromCamelCase("CamelCase"));
    }

    static String getSpacedFromCamelCase(String camelCase) {
        String[] str = camelCase.split("(?<=\\p{Lower}\\p{Upper})");
        str[1] = str[0].charAt((str[0].length() - 1)) + str[1];
        str[0] = str[0].substring(0, str[0].length() - 1);
        return Stream.of(str).collect(Collectors.joining("_"));
    }
}
