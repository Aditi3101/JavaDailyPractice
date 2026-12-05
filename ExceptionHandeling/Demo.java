package ExceptionHandeling;

public class Demo {

	public static void main(String[] args) {
			int arr[] =new int[3];
			

		try {
			arr[4]=17;

		} catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
		}
	}
}
