package Singleton;

public class PrinterMain {

	public static void main(String[] args) {

		Printer p1 = Printer.getInstance();
		Printer p2 = Printer.getInstance();

		p1.print();
		p2.print();

		System.out.println(p1 == p2);
	}
}
