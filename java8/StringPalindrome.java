package java8;

public class StringPalindrome {

	

	    public static void main(String[] args) {

	        String str = "madam";

	        String reverse = new StringBuilder(str)
	                .reverse()
	                .toString();

	        boolean result = str.equals(reverse);

	        System.out.println(result);
	    }
	}

