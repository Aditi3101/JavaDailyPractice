package family1;

public class Grandfather {
	
	protected void vehicle() {
		
		System.out.println("Protected:Car");		
	}
	
	private void gold_assest() {
		System.out.println("private:Gold chain");
	}
	
	void home() {
		System.out.println("Bunglow");
	}

	public void surname() {
		System.out.println("Public:Chavan");

	}
	public static void main(String[] args) {
		Grandfather g1=new Grandfather();
		g1.vehicle();
		g1.home();
		g1.surname();
		g1.gold_assest();		
	}
}
