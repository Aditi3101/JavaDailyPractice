package FileHandaling;


import java.io.FileOutputStream;

public class DataInsertion {

	public static void main(String[] args) throws Exception {
		
		FileOutputStream f = new FileOutputStream("D:\\Aditi-Personal\\FileHandling\\text.txt");
		
		f.write('A');
		
		System.out.println(".............................");
		
		FileOutputStream f1 = new FileOutputStream("D:\\Aditi-Personal\\FileHandling\\get.txt");
		
		String str = "Hello World";
		
		byte arr[] =str.getBytes();
		
		f1.write(arr);


	}

}
