package FileHandaling;

import java.io.File;

public class FolderCreation {

	public static void main(String[] args) {
		File f=new File("D:\\Aditi-Personal\\FileHandling\\test");
		
		if(f.exists()) {
			System.out.println("Folder Already Existed");
			
		}
		else {
			f.mkdir();
			System.out.println("Folder Created");
	
		}
		
	}
}
