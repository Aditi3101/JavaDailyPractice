package FileHandaling;


import java.io.*;

class Student implements Serializable {
    int rollNo;
    String name;

    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }
}

public class SerializationDemo {
    public static void main(String[] args) throws IOException {

        Student s1 = new Student(101, "Aditi");

		FileOutputStream fos = new FileOutputStream("D:\\Aditi-Personal\\FileHandling\\S.txt");

        ObjectOutputStream oos = new ObjectOutputStream(fos);

        oos.writeObject(s1);
        oos.close();

        System.out.println("Serialization successful!");
    }
}