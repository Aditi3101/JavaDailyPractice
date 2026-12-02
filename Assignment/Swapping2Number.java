package Assignment;

import java.util.Scanner;

public class Swapping2Number {
//	1.swap two varible without third variable



	public static void main(String[] args) {

		int a, b;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the value of a:");
		a = sc.nextInt();
		System.out.println("Enter the value of b:");
		b=sc.nextInt();
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("a: " + a +" "+"b: "+ b );
	}
}
