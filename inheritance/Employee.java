package com.inheritance;

//write a code for employee list find list of a=employee whose salary is above 5000.
public class Employee {

    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

  
    public double getSalary() {
        return salary;
    }

    
    @Override
    public String toString() {
        return "Employee ID : " + id +
               "\nEmployee Name : " + name +
               "\nEmployee Salary : " + salary;
    }
}