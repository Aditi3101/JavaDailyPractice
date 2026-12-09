package java8;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class UniqueDataFromArray {

	public static void main(String[] args) {

		int[] arr = { 1, 1, 3, 2, 5, 2, 6 };

		String a = "Aditi";

		Arrays.stream(arr).distinct().forEach(System.out::println);

		Map<Character, Long> result = a.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(c -> c, Collectors.counting()));

		System.out.println(result);

	}

}
