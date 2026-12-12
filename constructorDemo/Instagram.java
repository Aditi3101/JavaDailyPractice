package constructorDemo;

public class Instagram {

       public static Instagram n1;
       
       static {
    	    n1=new Instagram();
       }
	
	    private Instagram() {
	        System.out.println("Private Constructor Called");
	    }
	    
//	    public static  Instagram accessData() {
//	    	
//	    	return n1;
//	    }
//	    
	   
	    public void uploadVideo() {
	        System.out.println("Video");
	    }
	    


	  
	    public void uploadImage() {
	        System.out.println("Image");
	    }

		public static Instagram accessData() {
			// TODO Auto-generated method stub
			return n1;
		}
	}

