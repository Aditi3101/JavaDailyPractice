package FileHandaling;

import java.io.FileInputStream;
import java.io.SequenceInputStream;

public class Fruit {

	public static void main(String[] args) throws Exception{
		FileInputStream f1=new FileInputStream("D:\\Aditi-Personal\\FileHandling\\Fruit.txt");
		FileInputStream f2=new FileInputStream("D:\\Aditi-Personal\\FileHandling\\List.txt");
		
		SequenceInputStream s=new SequenceInputStream(f1, f2);
		
		int i=0;
		while((i=s.read())!=-1) {
			
			System.out.print((char)i);
			
		}
	
	}
	
}
