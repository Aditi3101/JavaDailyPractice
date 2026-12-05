package ExceptionHandeling;

public class MainSync {
	

	    public static void main(String[] args) {

	        SharedDataSynch data = new SharedDataSynch();

	        ProducerSync p = new ProducerSync(data);
	        ConsumerSync c = new ConsumerSync(data);

	        p.start();
	        c.start();
	    }
	}

