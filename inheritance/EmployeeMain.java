package com.inheritance;
import java.util.ArrayList;
import java.util.Scanner;


public class EmployeeMain {
	
	

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        ArrayList<Employee> empList = new ArrayList<>();

	        System.out.print("Enter number of employees: ");
	        int n = sc.nextInt();

	        for (int i = 0; i < n; i++) {

	            System.out.println("\nEnter Details of Employee " + (i + 1));

	            System.out.print("Enter Employee ID: ");
	            int id = sc.nextInt();

	            sc.nextLine(); 

	            System.out.print("Enter Employee Name: ");
	            String name = sc.nextLine();

	            System.out.print("Enter Employee Salary: ");
	            double salary = sc.nextDouble();

	            empList.add(new Employee(id, name, salary));
	        }

	        double maxSalary = Double.MIN_VALUE;

	        System.out.println("\nEmployees whose salary is above 5000\n");

	        for (Employee emp : empList) {

	            if (emp.getSalary() > 5000) {
	                System.out.println(emp);
	                
	            }

	            if (emp.getSalary() > maxSalary) {
	                maxSalary = emp.getSalary();
	            }
	        }

	        System.out.println("Maximum Salary = " + maxSalary);

	        sc.close();
	    }
	
}
