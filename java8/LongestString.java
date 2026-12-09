package java8;

import java.util.*;

public class LongestString {

    public static void main(String[] args) {

        List<String> names = Arrays.asList(
                "Aditi", "Rahul", "Christopher", "Amit"
        );

        String longest = names.stream()
                              .max(Comparator.comparing(
                                      String::length
                              ))
                              .get();

        System.out.println("Longest String: " + longest);
    }
}