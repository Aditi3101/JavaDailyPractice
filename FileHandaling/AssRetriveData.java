package FileHandaling;

import java.io.FileInputStream;

public class AssRetriveData {

	public static void main(String[] args) throws Exception {

		FileInputStream f1=new FileInputStream("D:\\Aditi-Personal\\FileHandling\\F2\\test.txt");
		
		int a=f1.read();
		
		
		System.out.println((char) a);
		
		System.out.println(".......................................");
		
		FileInputStream f2=new FileInputStream("D:\\Aditi-Personal\\FileHandling\\F2\\test2.txt");

		int i=0;
	
		while((i=f2.read())!=-1) {
			System.out.print((char)i);
		}

	}

}
