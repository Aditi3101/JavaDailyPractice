package Collection;

import java.util.*;

public class AssSecondMax {

	public static void findSecondMax() {

		int[] arr = { 10, 50, 30, 80, 60, 80 };

		Set<Integer> set = new TreeSet<>();

		
		for (int i = 0; i < arr.length; i++) {
			set.add(arr[i]);
		}

		System.out.println("Sorted Set -> " + set);

		
		List<Integer> list = new ArrayList<>(set);

		int secondMax = list.get(list.size() - 2);

		System.out.println("Second Maximum -> " + secondMax);
	}

	public static void main(String[] args) {

		findSecondMax();
	}
}
