package ExceptionHandeling;

public class TestDemo  {

	 public static void main(String[] args)  {
	Demo1 d1=new Demo1();
	
	Demo1 d2=new Demo1();
	Demo1 d3=new Demo1();
	
	
	
	System.out.println("d1 getName:" + d1.getName() +" " + d1.getState());
	System.out.println("d2 getName:" + d2.getName() +" " + d2.getState());
	System.out.println("d3 getName:" + d3.getName() +" " + d3.getState());
	
	System.out.println("..................................................." );
	
	d1.start();
	System.out.println("d1 getName:" + d1.getName() +" " + d1.getState());
	System.out.println("d2 getName:" + d2.getName() +" " + d2.getState());
	System.out.println("d3 getName:" + d3.getName() +" " + d3.getState());
	
	System.out.println("..................................................." );
	
	d2.start();
	System.out.println("d1 getName:" + d1.getName() +" " + d1.getState());
	System.out.println("d2 getName:" + d2.getName() +" " + d2.getState());
	System.out.println("d3 getName:" + d3.getName() +" " + d3.getState());
	
	System.out.println("..................................................." );

	d3.start();
	System.out.println("d1 getName:" + d1.getName() +" " + d1.getState());
	System.out.println("d2 getName:" + d2.getName() +" " + d2.getState());
	System.out.println("d3 getName:" + d3.getName() +" " + d3.getState());
	
	System.out.println("..................................................." );

	 }
}
