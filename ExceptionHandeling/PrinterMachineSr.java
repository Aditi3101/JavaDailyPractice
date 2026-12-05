package ExceptionHandeling;

public class PrinterMachineSr extends Thread{

	PrinterMachine p ;

	PrinterMachineSr(PrinterMachine p) {
		
		
		this.p=p;
		
	}

	@Override
	public void run() {
		p.print();
	
	}
}
