package java8;

import java.util.*;

public class SecondHighest {
    public static void main(String[] args) {
        List<Integer> list =
            Arrays.asList(10, 50, 30, 50, 40, 20);

        Integer result = list.stream()
            .distinct()
            .sorted(Comparator.reverseOrder())
            .skip(1)
            .findFirst()
            .orElse(null);

        System.out.println(result);
    }
}