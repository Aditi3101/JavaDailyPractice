package Collection;

import java.util.ArrayList;

public class AssignmentGeneric {

	public static void main(String[] args) {

		
		ArrayList<String> list1 = new ArrayList<String>();
		ArrayList<String> list2 = new ArrayList<String>();
		
		list1.add("Java");
		list1.add("Python");
		list1.add("HTML");
		list1.add("CSS");

		list2.add("JavaScript");
		list2.add("React");
		list2.add("Node");
		list2.add("SQL");

		System.out.println("List 1: " + list1);
		System.out.println("List 2: " + list2);

		System.out.println("Does List 1 contain Java? " + list1.contains("Java"));
		System.out.println("Does List 2 contain React? " + list2.contains("React"));
		System.out.println(".....................................................");

		list1.remove("HTML");
		list2.remove("SQL");

		System.out.println("List 1: " + list1);
		System.out.println("List 2: " + list2);
		System.out.println(".....................................................");
		
		System.out.println("Size of List 1: " + list1.size());
		System.out.println("Size of List 2: " + list2.size());
		
		System.out.println(".....................................................");

		System.out.println("Element at index 1 in List 1: " + list1.get(1));

		System.out.println(".....................................................");

		list1.set(1, "Spring");

		System.out.println("List 1 after update: " + list1);

		System.out.println(".....................................................");

		System.out.println("Is List 1 empty? " + list1.isEmpty());

		System.out.println(".....................................................");

		list1.addAll(list2);

		System.out.println("List 1 after addAll: " + list1);

		System.out.println(".....................................................");

		System.out.println("Are List 1 and List 2 equal? " + list1.equals(list2));

		System.out.println(".....................................................");

		list2.clear();

		System.out.println("List 2 after clear: " + list2);
	}
}





