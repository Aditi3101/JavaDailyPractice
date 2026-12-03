package FileHandaling;

import java.io.File;

public class AssFolderDelete {

public static void main(String[] args) {
		
		File f = new File("D:\\Aditi-Personal\\FileHandling\\F2");

		if (f.exists()) {
			f.delete();
			System.out.println("Folder delete sucessfullly");

		} else {
			System.out.println("Sorry Folder Does not exist");
		}
	}
}
