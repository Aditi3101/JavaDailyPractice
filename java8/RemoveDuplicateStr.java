package java8;

import java.util.Collections;
import java.util.stream.Collectors;


public class RemoveDuplicateStr {
	
	public static void main(String[] args) {
		 

		String str="Sangamma";
		String result=str.chars().distinct().mapToObj(a->String.valueOf((char)a))
				.collect(Collectors.joining());
		
		System.out.println(result);
	}

}
