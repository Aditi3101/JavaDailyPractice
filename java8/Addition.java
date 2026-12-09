package java8;

@FunctionalInterface
interface AdditionInterface {

    int add(int a, int b);
}

public class Addition {

    public static void main(String[] args) {

        AdditionInterface obj = (a, b) -> a + b;

        System.out.println("Addition: " + obj.add(10, 20));
    }
}