package java8;

import java.util.*;

public class OddNumbers {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(
                10, 15, 20, 25, 30, 35
        );

        System.out.println("Odd Numbers:");

        list.stream()
            .filter(n -> n % 2 != 0)
            .forEach(System.out::println);
    }
}