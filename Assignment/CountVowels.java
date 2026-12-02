package Assignment;

import java.util.Scanner;

public class CountVowels {
	
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a string: ");
	        String str = sc.nextLine();

	        String result = "";
	        int vowelCount = 0;

	        for (int i = 0; i < str.length(); i++) {

	            char ch = str.charAt(i);

	            // Count vowels
	            if (ch == 'a' || ch == 'e' || ch == 'i' ||
	                ch == 'o' || ch == 'u' ||
	                ch == 'A' || ch == 'E' || ch == 'I' ||
	                ch == 'O' || ch == 'U') {

	                vowelCount++;
	            }

	            // Remove duplicate characters
	            if (result.indexOf(ch) == -1) {
	                result = result + ch;
	            }
	        }

	        System.out.println("Number of vowels = " + vowelCount);
	        System.out.println("After removing duplicates = " + result);

	        sc.close();
	    }
	}
