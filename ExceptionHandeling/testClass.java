package ExceptionHandeling;

public class testClass {

	public static void main(String[] args) {
		PrinterMachine p1=new PrinterMachine();
		PrinterMachineSr u1=new PrinterMachineSr(p1);
		PrinterMachineSr u2=new PrinterMachineSr(p1);
		PrinterMachineSr u3=new PrinterMachineSr(p1);
		
		u1.start();
		u2.start();
		u3.start();
		
	}
}
