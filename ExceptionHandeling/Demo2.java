package ExceptionHandeling;

public class Demo2 {

	public static void main(String[] args) {

		try {
			int a = 10 / 0;
			
		}

		catch (ArithmeticException e) {
			System.out.println("Arithmetic Exception");
		}

		catch (Exception e) {
			System.out.println("Exception");
		}
	}
}
