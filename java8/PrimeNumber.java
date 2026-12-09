package java8;


import java.util.stream.IntStream;

public class PrimeNumber {
    public static void main(String[] args) {
        int n = 17;

        boolean isPrime = n >= 2 &&
            IntStream.rangeClosed(2, (int) Math.sqrt(n))
                .noneMatch(i -> n % i == 0);

        if (isPrime) {
            System.out.println(n + " is prime");
        } else {
            System.out.println(n + " is not prime");
        }
    }
}
