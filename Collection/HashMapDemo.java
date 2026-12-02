package Collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class HashMapDemo {

	public static void main(String[] args) {
		
		Map<Integer, String> emp=new HashMap<>();
		
		emp.put(1, "Aditi");
		emp.put(2, "sayali");
		emp.put(3, "sauju");
		emp.put(4, "kshitij");
		emp.put(5, "kaustubh");
		
		System.out.println(emp.get(1));
		
		Iterator<Map.Entry<Integer, String>> i=emp.entrySet().iterator() ;
		while(i.hasNext()) {
			Map.Entry<Integer, String> i1=i.next();
			System.out.println(i1.getKey() + " " + i1.getValue());
		}
		
		if(emp.containsKey(4)) {
		System.out.println(emp.get(4));
		}
		
		System.out.println("Remove:"+emp.remove(2));
		
		for (Map.Entry<Integer, String> entry : emp.entrySet()) {
		    System.out.println(
		        entry.getKey() + " : " + entry.getValue()
		    );
		}//Navigation map assignment

	}

}
