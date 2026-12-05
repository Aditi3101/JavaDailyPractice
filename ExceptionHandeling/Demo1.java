package ExceptionHandeling;

public class Demo1 extends Thread {

 @Override
 public void run() {
	 String t=Thread.currentThread().getName();
	 System.out.println("Thread Running" + t);

	super.run();
 }
}
