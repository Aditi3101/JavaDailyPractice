package ExceptionHandeling;

public class ProducerSync extends Thread {
	

	    SharedDataSynch data;

	    ProducerSync(SharedDataSynch data) {
	        this.data = data;
	    }

		@Override
		public void run() {
			for (int i = 1; i <= 5; i++) {
				data.produce(i);
		}

//	    public void run() {
//
//	        for (int i = 1; i <= 5; i++) {
//
//	            data.produce(i);
//	        }
	    }
	}

