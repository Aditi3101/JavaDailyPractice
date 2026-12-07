package Singleton;

public class SingletonNM {

	    private static SingletonNM obj;

	    private SingletonNM() {
	        System.out.println("Object Created");
	    }

	    public SingletonNM getInstance() {

	        if (obj == null) {
	            obj = new SingletonNM();
	        }

	        return obj;
	    }
	}



