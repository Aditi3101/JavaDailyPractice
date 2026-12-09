package java8;

import java.util.HashSet;
import java.util.Set;

public class FirstRepeatedCharacter {
    public static void main(String[] args) {
        String str = "programming";

        Set<Character> seen = new HashSet<>();

        Character result = str.chars()
            .mapToObj(c -> (char) c)
            .filter(c -> !seen.add(c))
            .findFirst()
            .orElse(null);

        System.out.println("First repeated character: " + result);
    }
}
