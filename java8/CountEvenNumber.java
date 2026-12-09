package java8;


import java.util.Arrays;
import java.util.List;

public class CountEvenNumber {
    public static void main(String[] args) {
        List<Integer> numbers =
            Arrays.asList(10, 15, 20, 25, 30, 35, 40);

        long count = numbers.stream()
            .filter(n -> n % 2 == 0)
            .count();

        System.out.println("Even count: " + count);
    }
}
