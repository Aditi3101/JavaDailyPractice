package Collection;

import java.util.*;

public class SetDemo {

	public static void main(String[] args) {

		Set<Integer> numbers = new HashSet<>();

		numbers.add(12);
		numbers.add(22);
		numbers.add(22);//Unsorted and duplicate not allowed
		numbers.add(434);
		numbers.add(null);
	
		//System.out.println("HashSet->" + numbers);
		
//		numbers.clear();
//		System.out.println("HashSet->" + numbers);
//		
		numbers.contains(numbers);
		System.out.println("HashSet->" + numbers);
		
		

		Iterator<Integer> i = numbers.iterator();
		while (i.hasNext()) {
			System.out.println(i.next());
		}
		
		System.out.println("........................................................." );

		Set<String> numbers1 = new LinkedHashSet<>();

		System.out.println("LinkedHashSet->");
		
		numbers1.add("Aditi");
		numbers1.add("Chavan");
		numbers1.add("Saujannya");
		numbers1.add("Sayali");

		Iterator<String> i2 = numbers1.iterator();

		while (i2.hasNext()) {
			System.out.println(i2.next());

		}

		System.out.println("........................................................." );

		Set<Integer> numbers3 = new TreeSet<>();
		
		numbers3.add(34);
		numbers3.add(2);
		numbers3.add(3);
		numbers3.add(4);
		
		System.out.println("TreeSet->");

		Iterator<Integer> i3 = numbers3.iterator();

		while (i3.hasNext()) {
			System.out.println(i3.next());

		}
//one null vlaue is alowed in hashset
	}
}
