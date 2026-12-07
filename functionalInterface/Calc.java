package functionalInterface;

//@FunctionalInterface
//interface Calc {
//
//    int add(int a, int b);
//   
//} If we use this method then we hae to create every time interface for every method(like substraction)

@FunctionalInterface
interface Calculator {

    int calculate(int a, int b);
}