package java8;

import java.util.ArrayList;
import java.util.Collections;

public class SecondMinimum {
	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<>();

		list.add(50);
		list.add(20);
		list.add(10);
		list.add(40);
		list.add(30);

		System.out.println("Original ArrayList: " + list);

		Collections.sort(list);

		System.out.println("Sorted ArrayList: " + list);

		int secondMinimum = list.get(1);

		System.out.println("Second Minimum: " + secondMinimum);
	}
}