package ExceptionHandeling;

public class Sample1 {

	public static void main(String[] args) {
		Sample s1 = new Sample();
		System.out.println(s1);
		Thread t1 = new Thread(s1);
		System.out.println(t1);
		t1.start();
		//name.id,priority state get and some are set karun print karychet syso madhe

		
		System.out.println("Thread Name is:" + t1.getName());
		System.out.println("Thread Id Is:"+ t1.threadId());
		//t1.getId();
		 t1.setDaemon(false);
		 System.out.println("Thread priority Is:"+t1.getPriority());
		 System.out.println("Thread State Is:"+t1.getState());	
		
	}


}
