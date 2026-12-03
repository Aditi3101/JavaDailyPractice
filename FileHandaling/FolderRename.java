package FileHandaling;

import java.io.File;

public class FolderRename {

	public static void main(String[] args) {
		File f1=new File("D:\\Aditi-Personal\\FileHandling\\test");
		File f2=new File("D:\\Aditi-Personal\\FileHandling\\Demo");

		if(f1.exists()) {
			f1.renameTo(f2);
			//f2.delete();
			System.out.println("Folder rename sucessfullly");
			
		}
		else
		{
			System.out.println("Sorry Folder Does not exist");
			}
		}

}
