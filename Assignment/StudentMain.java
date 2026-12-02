package Assignment;

import java.util.Scanner;

public class StudentMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine(); 

        System.out.println("Enter Name: ");
        String name = sc.nextLine();

       
        Student s1 = new Student(roll, name);


        Student s2 = s1.getStudent();

        s2.display();

        sc.close();
    }
}