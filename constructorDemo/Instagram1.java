package constructorDemo;

//Singleton class
public class Instagram1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Instagram i=Instagram.accessData();
		
		i.uploadImage();
		i.uploadVideo();
		
		Instagram i2=Instagram.accessData();
		System.out.println(i==i2);
		

	}

}
