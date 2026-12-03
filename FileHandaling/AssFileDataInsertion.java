package FileHandaling;

import java.io.FileOutputStream;

public class AssFileDataInsertion {

	public static void main(String[] args) throws Exception {

		FileOutputStream f = new FileOutputStream("D:\\Aditi-Personal\\FileHandling\\F2\\test.txt");

		f.write('A');

		System.out.println(".............................");

		FileOutputStream f1 = new FileOutputStream("D:\\Aditi-Personal\\FileHandling\\F2\\test2.txt");

		String str = "Welcome to my world";

		byte arr[] = str.getBytes();

		f1.write(arr);

	}
}
