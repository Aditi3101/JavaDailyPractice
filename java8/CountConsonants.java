package java8;

public class CountConsonants {

    public static void main(String[] args) {

        String str = "programming";

        long count = str.toLowerCase()
                .chars()
                .filter(c -> Character.isLetter(c))
                .filter(c -> "aeiou".indexOf(c) == -1)
                .count();

        System.out.println(count);
    }
}
