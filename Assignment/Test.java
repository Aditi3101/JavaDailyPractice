package Assignment;

public class Test {
	
	public static void main(String[] args) {
		
//		int a=126;
//		int b=126;
//		
//		Integer c=127;
//		Integer d=127;
//		
//		
//		
//		System.out.println(a==b);
//		System.out.println(c==d);
		
		String a="abc";
		String b="abc";
		
		String c=new String("abc");
		String d=new String("abc");
		
		System.out.println(a.equals(b));//true
		System.out.println(a==b);//true
		
		System.out.println(c.equals(d));//true
		System.out.println(c==d);//false
		
		System.out.println(a.equals(c));//true
		System.out.println(a==c);//false
		
		
		
	}

}
