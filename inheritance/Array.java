package com.inheritance;

import java.util.Scanner;

public class Array {
	//write code having string array find character count for each word
	
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter number of words: ");
	        int n = sc.nextInt();

	        String[] arr = new String[n];

	        System.out.println("Enter words:");
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.next();
	        }

	        System.out.println("\nCharacter count of each word:");

	        for (String word : arr) {
	            System.out.println(word + " = " + word.length() + " characters");
	        }

	        sc.close();
	    }
	}