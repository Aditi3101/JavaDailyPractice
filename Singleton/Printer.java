package Singleton;

class Printer {

    // Step 1: Create one object
   private static Printer obj; //= new Printer();
	
	
    // Step 2: Make constructor private
    private Printer() {
        System.out.println("Printer Created"+obj);
    }

    // Step 3: Return the same object
//     static  {
//    	 obj = new Printer();
//    }
     public static  Printer getInstance() {

    	return obj;
     }
     {
    	 
    	 
    	 if(obj==null) {
    		 obj=new Printer();
    	 }
     }
     

    public void print() {
        System.out.println("Printing...");
    }
}