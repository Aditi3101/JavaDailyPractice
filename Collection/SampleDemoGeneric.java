package Collection;

import java.util.ArrayList;
import java.util.Iterator;



public class SampleDemoGeneric {

	public static void main(String[] args) {
		
		ArrayList<String> hero=new ArrayList();
		hero.add("Salman");
		hero.add("Sharukh");
		hero.add("Hritik");
		
		ArrayList<String> heroine=new ArrayList();
		heroine.add("Madhuri");
		heroine.add("Priyanka");
		heroine.add("Katrina");
		
		ArrayList<String> film=new ArrayList();
		film.add("3 idiots");
		film.addAll(hero);
		film.addAll(heroine);
		
		System.out.println("Films Elements are:" );
		
		Iterator it=film.iterator();
		
		while(it.hasNext()) {
			
			System.out.println(it.next());
		}
			
	}
}
