package FileHandaling;

import java.io.FileInputStream;

public class RetriveData {

	public static void main(String[] args) throws Exception {

		FileInputStream f1=new FileInputStream("D:\\Aditi-Personal\\FileHandling\\text.txt");
		
		int a=f1.read();
		
		
		System.out.println((char) a);//Casting
		
		System.out.println(".......................................");
		
		FileInputStream f2=new FileInputStream("D:\\Aditi-Personal\\FileHandling\\get.txt");

		int i=0;
	
		while((i=f2.read())!=-1) {
			System.out.print((char)i);
		}

	}

}
