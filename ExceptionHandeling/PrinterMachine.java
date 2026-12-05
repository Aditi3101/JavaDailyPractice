package ExceptionHandeling;

public class PrinterMachine extends Thread {

	synchronized void print() {

		for (int i = 1; i <= 5; i++) {

			System.out.println("Values are:" + i);

			try {
				Thread.sleep(500);
			}
			 catch (InterruptedException  e) {
				System.out.println("IE Handel");
			}
			
		}
	}

}
