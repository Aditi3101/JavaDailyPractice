package FileHandaling;

import java.io.File;

public class AssFolderCreation {

	public static void main(String[] args) {
		File f=new File("D:\\Aditi-Personal\\FileHandling\\F1");
		
		if(f.exists()) {
			System.out.println("Folder Already Existed");
			
		}
		else {
			f.mkdir();
			System.out.println("Folder Created");
	
		}
	}
}
