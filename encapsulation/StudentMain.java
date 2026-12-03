package encapsulation;

public class StudentMain {

	public static void main(String[] args) {

        Student s = new Student();

        // Set values
        s.setRollNo(101);
        s.setName("Aditi");

        // Get values
        System.out.println("Roll No: " + s.getRollNo());
        System.out.println("Name: " + s.getName());
    }
}
