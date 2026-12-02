package Collection;

import java.util.*;

public class AssFrequncyChar {

	    public static void findFrequency() {

	        String str = "hello";

	        Map<Character, Integer> map = new HashMap<>();

	        for (int i = 0; i < str.length(); i++) {

	            char ch = str.charAt(i);

	            if (map.containsKey(ch)) {
	                map.put(ch, map.get(ch) + 1);
	            } else {
	                map.put(ch, 1);
	            }
	        }

	        System.out.println("Character Frequency -> " + map);
	    }

	    public static void main(String[] args) {

	        findFrequency();
	    }
	}

