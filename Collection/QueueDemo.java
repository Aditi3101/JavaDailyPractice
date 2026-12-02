package Collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {

	    public static void main(String[] args) {

	        Queue<String> q = new LinkedList<String>();

	       
	        q.add("Aditi");
	        q.offer("Chavan");
	        q.offer("Java");
	        q.offer("Collection");

	        System.out.println("Queue: " + q);

	       
	        Iterator<String> i = q.iterator();

	        System.out.println("\nElements using Iterator:");

	        while (i.hasNext()) {
	            String value = i.next();
	            System.out.println(value);
	        }

	        
	        System.out.println("\nPeek: " + q.peek());

	       
	        System.out.println("Element: " + q.element());

	        
	        System.out.println("Contains Java: " + q.contains("Java"));

	        
	        System.out.println("Size: " + q.size());

	        System.out.println("Is Empty: " + q.isEmpty());

	        
	        System.out.println("\nPoll: " + q.poll());

	        
	        System.out.println("Queue after poll:");

	        Iterator<String> i2 = q.iterator();

	        while (i2.hasNext()) {
	            System.out.println(i2.next());
	        }

	        System.out.println("\nRemove: " + q.remove());

	        
	        System.out.println("Queue after remove:");

	        Iterator<String> i3 = q.iterator();

	        while (i3.hasNext()) {
	            System.out.println(i3.next());
	        }

	       //covert to array
	        Object[] arr = q.toArray();

	        System.out.println("\nArray elements:");

	        for (Object x : arr) {
	            System.out.println(x);
	        }

	        
	        q.clear();

	        System.out.println("\nAfter clear:");

	        Iterator<String> i4 = q.iterator();

	        while (i4.hasNext()) {
	            System.out.println(i4.next());
	        }

	        System.out.println("Is Empty: " + q.isEmpty());
	    }
	}

