package ExceptionHandeling;

public class SharedDataSynch {
	
	    int value;
	    boolean available = false;

	    synchronized void produce(int value) {

	        this.value = value;
	        available = true;

	        System.out.println("Produced: " + value);

	        notify();
	    }

	    synchronized void consume() {

	        while (!available) {

	            try {
	                wait();
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        }

	        System.out.println("Consumed: " + value);

	        available = false;
	    }
	}
