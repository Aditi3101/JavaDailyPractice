package Assignment;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a;
		int fact=1;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number you want:");
		a = sc.nextInt();
		
		for(int i=1;i<=a;i++) {
		
		fact=fact*i;
		
		System.out.println("fact:"+fact);
		}
		

	}

}
