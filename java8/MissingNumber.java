package java8;

import java.util.*;

public class MissingNumber {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(
                1, 2, 3, 5, 6
        );

        int n = 6;

        int expectedSum = n * (n + 1) / 2;

        int actualSum = 0;

        for (Integer number : list) {
            actualSum += number;
        }

        int missing = expectedSum - actualSum;

        System.out.println("Missing Number: " + missing);
    }
}