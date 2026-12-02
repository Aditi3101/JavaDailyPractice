package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class SampleDemoAL {

	public static void main(String[] args) {

		ArrayList arr = new ArrayList();
		arr.add(1);
		arr.add(null);
		arr.add(2.4);
		arr.add("A");

		System.out.println(arr);

		arr.add(2, 15);
		System.out.println(arr);

		arr.remove(2);
		System.out.println(arr);

		arr.set(1, "Hello");
		System.out.println(arr);

		System.out.println("Array list elements are");

		Iterator i1 = arr.iterator();

		while (i1.hasNext()) {
			System.out.println(i1.next());

		}
		
		System.out.println("...................................................");
		
		ListIterator i2=arr.listIterator();

		while (i2.hasNext()) {
			System.out.println(i2.next());

		}
		
		
		System.out.println("...................................................");

		while (i2.hasPrevious()) {
			System.out.println(i2.previous());

		}

		arr.trimToSize();
		arr.clear();
		System.out.println(arr);

	}
}
