package functionalInterface;

public class CalcMain {

	public static void main(String[] args) {

//		Calc cal = (a, b) -> a + b;
//
//		System.out.println("Addition = " + cal.add(10, 20));
		
		Calculator c1 = (a, b) -> a + b;
		Calculator c2 = (a, b) -> a - b;
		Calculator c3 = (a, b) -> a * b;
		Calculator c4 = (a, b) -> a / b;



		System.out.println(c1.calculate(10, 5));
		System.out.println(c2.calculate(10, 5));
		System.out.println(c3.calculate(10, 5));
		System.out.println(c4.calculate(10, 5));
	}
}
