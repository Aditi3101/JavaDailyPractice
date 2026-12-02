package Assignment;

import java.util.Scanner;

public class LoginDetails {
	
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter Username: ");
	        String user = sc.nextLine();

	        System.out.println("Enter Password: ");
	        String pass = sc.nextLine();

	        
	        Login obj = new Login(user, pass);

	       
	        if (obj.checkLogin()) {
	            System.out.println("Login Successful");
	        } else {
	            System.out.println("Invalid Username or Password");
	        }

	        sc.close();
	    }
	}


