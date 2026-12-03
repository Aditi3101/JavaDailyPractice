package family1;

public class Daughter extends Grandfather {

	public static void main(String[] args) {
		Grandfather g1=new Grandfather();
		g1.vehicle(); //This protected  access pecifier are used in another package 
		g1.home();; //This  default access pecifier are used in another package
		g1.surname();
		//g1.gold_assest();	//Unable to access private method in another class	
	}

}
