package ExceptionHandeling;

public class ConsumerSync extends Thread{

	

	    SharedDataSynch data;

	    ConsumerSync(SharedDataSynch data) {
	        this.data = data;
	    }

		@Override
		public void run() {
			for (int i = 1; i <= 5; i++) {
	
					            data.consume();
		}

	    
	    }
	}

