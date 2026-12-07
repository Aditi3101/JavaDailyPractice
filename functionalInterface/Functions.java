package functionalInterface;

import java.util.*;
import java.util.concurrent.Callable;
import java.util.function.*;

public class Functions {

    public static void main(String[] args) throws Exception {

        // 1. Runnable
        Runnable runnable = () -> {
            System.out.println("Runnable : Task is running");
        };
        runnable.run();

        System.out.println("----------------------");

        // 2. Comparator 
        List<Integer> list = Arrays.asList(50, 10, 30, 20);

        Comparator<Integer> comparator = (a, b) -> a - b;

        Collections.sort(list, comparator);

        System.out.println("Comparator : " + list);

        System.out.println("----------------------");

        // 3. Callable
        Callable<String> callable = () -> {
            return "Callable : Task Completed";
        };

        System.out.println(callable.call());

        System.out.println("----------------------");

        // 4. Predicate
        Predicate<Integer> predicate = num -> num % 2 == 0;

        System.out.println("Predicate (10): " + predicate.test(10));
        System.out.println("Predicate (15): " + predicate.test(15));

        System.out.println("----------------------");

        // 5. Function
        Function<Integer, Integer> function = num -> num * num;

        System.out.println("Function (Square of 5): " + function.apply(5));

        System.out.println("----------------------");

        // 6. Consumer
        Consumer<String> consumer = name -> {
            System.out.println("Consumer : Hello " + name);
        };

        consumer.accept("Aditi");

        System.out.println("----------------------");

        // 7. Supplier
        Supplier<String> supplier = () -> {
            return "Supplier : Welcome to Java";
        };

        System.out.println(supplier.get());
    }
}