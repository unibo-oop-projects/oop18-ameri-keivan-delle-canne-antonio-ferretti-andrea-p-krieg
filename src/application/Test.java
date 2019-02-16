package application;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test {

    public static void main(String[] args) {
        String camelCase = "CamelCaseCamelCase";
        System.out.println(Stream.of(camelCase.split("(?=\\p{Upper}\\p{Lower})")).collect(Collectors.joining("_")).toLowerCase());
    }

}
