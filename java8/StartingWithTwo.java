package java8;

import java.util.*;
import java.util.stream.Collectors;

public class StartingWithTwo {
    public static void main(String[] args) {
        List<Integer> list =
            Arrays.asList(12, 25, 34, 21, 45, 29, 56);

        List<Integer> result = list.stream()
            .filter(n -> String.valueOf(n).startsWith("2"))
            .collect(Collectors.toList());

        System.out.println(result);
    }
}
