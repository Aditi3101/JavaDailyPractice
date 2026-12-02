package Collection;

import java.util.Stack;

public class DemoStack {

	public static void main(String[] args) {
		
		Stack s1=new Stack();
		
		s1.push(12);
		s1.push("Aditi");
		s1.push('a');
		s1.push(4.5);
		
		System.out.println(s1);

		
		System.out.println(s1.pop());
		
		s1.push(null);
		s1.push("Chavan");
		
		System.out.println(s1.pop());
		
		System.out.println(s1);

	}

}
