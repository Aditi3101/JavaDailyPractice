package java8;

import java.util.*;
import java.util.stream.Collectors;

public class UpperCaseString {
    public static void main(String[] args) {
        List<String> names =
            Arrays.asList("aditi", "rahul", "priya");

        List<String> result = names.stream()
            .map(String::toUpperCase)
            .collect(Collectors.toList());

        System.out.println(result);
    }
}