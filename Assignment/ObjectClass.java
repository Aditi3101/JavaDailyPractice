package Assignment;

import java.util.Arrays;

public class ObjectClass {

	public static void main(String[] args) throws CloneNotSupportedException {

		int a[] = { 4, 6, 2, 8, 9, 1 };

		Arrays.sort(a);
		
		for (int i = a.length - 1; i >= 0; i--) {
			System.out.println(a[i]);
		}
		ObjectClass obj=new ObjectClass();
		
		int s=obj.hashCode();
		String t=obj.toString();
		//Object obj1=obj.clone();
		
		//System.out.println(obj1);	
		System.out.println(s);	
		System.out.println(t);	
		System.out.println(obj.getClass());
		System.out.println(obj.getClass().getName());
	}

	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return super.hashCode();
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString();
	}

	@Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		super.finalize();
	}
	
	
	
}
