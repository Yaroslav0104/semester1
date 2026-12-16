package semester1.practice14;

import java.util.LinkedHashMap;
import java.util.Map;

public class Task31FirstUniqueCharacter {
    public static Character findFirstUniqueChar(String text) {
        if (text == null || text.isEmpty()) {
            return null;
        }
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return null;
    }

    public static void main(String[] args) {
        System.out.println("abacabad -> " + findFirstUniqueChar("abacabad"));
        System.out.println("swiss -> " + findFirstUniqueChar("swiss"));
    }
}
