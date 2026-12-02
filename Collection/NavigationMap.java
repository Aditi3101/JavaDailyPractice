package Collection;

import java.util.NavigableMap;
import java.util.TreeMap;
public class NavigationMap {

	    public static void main(String[] args) {

	        NavigableMap<Integer, String> emp = new TreeMap<>();

	        emp.put(10, "Aditi");
	        emp.put(20, "Sayali");
	        emp.put(30, "Sauju");
	        emp.put(40, "Kshitij");
	        emp.put(50, "Kaustubh");

	        System.out.println(emp);

	        System.out.println("Lower key: " + emp.lowerKey(30));

	        System.out.println("Higher key: " + emp.higherKey(30));

	        System.out.println("Floor key: " + emp.floorKey(30));

	        System.out.println("Ceiling key: " + emp.ceilingKey(30));

	        System.out.println("First key: " + emp.firstKey());

	        System.out.println("Last key: " + emp.lastKey());

	        System.out.println("Descending map: " + emp.descendingMap());
	    }
	}

