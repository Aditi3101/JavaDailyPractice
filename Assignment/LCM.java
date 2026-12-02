package Assignment;

public class LCM {
	
	    public static void main(String[] args) {

	        int a = 12;
	        int b = 18;

	        int lcm;

	        for (int i = 1; ; i++) {

	            int value = a * i;

	            if (value % b == 0) {
	                lcm = value;
	                break;
	            }
	        }

	        System.out.println("LCM = " + lcm);
	    }
	}

