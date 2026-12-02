package Collection;

import java.util.Enumeration;
import java.util.Vector;

public class DemoVector {
	
	public static void main(String[] args) {
		
		Vector v1=new Vector<>();
		
		System.out.println("Cpacity"+ v1.capacity());
		System.out.println("Cpacity"+ v1.size());
		v1.add(23);
		v1.add("School");
		v1.add(1.4);
		v1.add('a');
		v1.add(null);
		
		
		System.out.println("Cpacity"+ v1.capacity());
		System.out.println("Cpacity"+ v1.size());
		v1.add(23);
		v1.add("School");
		v1.add(1.4);
		v1.add('a');
		
		System.out.println("Cpacity"+ v1.capacity());
		System.out.println("Cpacity"+ v1.size());
		v1.add(23);
		v1.add("School");
		v1.add(1.4);
		v1.add('a');
		
		Enumeration e1=v1.elements();
		
		while(e1.hasMoreElements()) {
			System.out.println(e1.nextElement());
		}
		
	}
}
