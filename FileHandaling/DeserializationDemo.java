package FileHandaling;

import java.io.*;

public class DeserializationDemo {
	public static void main(String[] args) throws IOException, ClassNotFoundException {

		FileInputStream fis = new FileInputStream("D:\\Aditi-Personal\\FileHandling\\S.txt");

		ObjectInputStream ois = new ObjectInputStream(fis);

		Student s1 = (Student) ois.readObject();
		ois.close();

		System.out.println("Roll No: " + s1.rollNo);
		System.out.println("Name: " + s1.name);
	}
}