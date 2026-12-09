package java8;

import java.util.*;

public class EvenNumber {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(
                10, 15, 20, 25, 30, 35
        );

        System.out.println("Even Numbers:");

        list.stream()
            .filter(n -> n % 2 == 0)
            .forEach(System.out::println);
    }
}