package com.inheritance;

//write a code array of integer find second max value

import java.util.Scanner;

public class LargestNumber2nd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int num : arr) {

            if (num > max) {
                secondMax = max;
                max = num;
            } else if (num > secondMax && num != max) {
                secondMax = num;
            }
        }

        if (secondMax == Integer.MIN_VALUE) {
            System.out.println("Second maximum value does not exist.");
        } else {
            System.out.println("Maximum Value = " + max);
            System.out.println("Second Maximum Value = " + secondMax);
        }

        sc.close();
    }
}
