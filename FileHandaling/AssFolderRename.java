package FileHandaling;

import java.io.File;

public class AssFolderRename {

	public static void main(String[] args) {
		File f1=new File("D:\\Aditi-Personal\\FileHandling\\F1");
		File f2=new File("D:\\Aditi-Personal\\FileHandling\\F2");

		if(f1.exists()) {
			f1.renameTo(f2);
			System.out.println("Folder rename sucessfullly");
			
		}
		else
		{
			System.out.println("Sorry Folder Does not exist");
			}
		}
}
