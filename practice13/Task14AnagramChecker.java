package semester1.practice13;

import java.util.HashMap;

public class Task14AnagramChecker {
    public static HashMap<Character, Integer> countChars(String text) {
        HashMap<Character, Integer> counts = new HashMap<>();
        if (text == null) {
            return counts;
        }
        String lower = text.toLowerCase();
        for (int i = 0; i < lower.length(); i++) {
            char ch = lower.charAt(i);
            if (ch != ' ') {
                counts.put(ch, counts.getOrDefault(ch, 0) + 1);
            }
        }
        return counts;
    }

    public static boolean areAnagrams(String a, String b) {
        return countChars(a).equals(countChars(b));
    }

    public static void main(String[] args) {
        System.out.println("listen / silent: " + areAnagrams("listen", "silent"));
        System.out.println("Java / avaj: " + areAnagrams("Java", "avaj"));
        System.out.println("hello / world: " + areAnagrams("hello", "world"));
    }
}
