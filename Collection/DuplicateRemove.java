package Collection;

import java.util.HashSet;

import java.util.*;

public class DuplicateRemove {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10, 20, 10, 30, 20, 40, 30);

		DuplicateRemove r=new DuplicateRemove();
		r.RemoveDuplicate(list);
		
	}

	public Set<Integer> RemoveDuplicate(List<Integer> list) {
		
		System.out.println("Original List->" + list);

		Set<Integer> s = new TreeSet<>(list);

		for (Integer a : list) {
			if (!(s.contains(a))) {
				s.add(a);
			}

		}

		System.out.println("Duplicate Remove List->" + s);
		
		return s;
	}
	
}
