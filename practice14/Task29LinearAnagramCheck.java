package semester1.practice14;

import java.util.HashMap;
import java.util.Map;

public class Task29LinearAnagramCheck {
    public static boolean areAnagrams(String a, String b) {
        if (a == null || b == null) {
            return false;
        }
        String s1 = a.toLowerCase();
        String s2 = b.toLowerCase();
        if (s1.length() != s2.length()) {
            return false;
        }

        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            counts.put(ch, counts.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i < s2.length(); i++) {
            char ch = s2.charAt(i);
            int next = counts.getOrDefault(ch, 0) - 1;
            if (next < 0) {
                return false;
            }
            counts.put(ch, next);
        }

        for (int c : counts.values()) {
            if (c != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("listen / silent: " + areAnagrams("listen", "silent"));
        System.out.println("літо / тіло: " + areAnagrams("літо", "тіло"));
        System.out.println("java / python: " + areAnagrams("java", "python"));
    }
}
