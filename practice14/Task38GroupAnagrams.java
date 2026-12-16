package semester1.practice14;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Task38GroupAnagrams {
    // Складність алгоритму: O(n * k log k), де n — кількість слів, а k — максимальна довжина слова.
    public static Map<String, List<String>> groupAnagrams(List<String> words) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String canonicalKey = new String(chars);
            groups.computeIfAbsent(canonicalKey, k -> new ArrayList<>()).add(word);
        }
        return groups;
    }

    public static void main(String[] args) {
        List<String> words = List.of("eat", "tea", "tan", "ate", "nat", "bat", "tab");
        Map<String, List<String>> grouped = groupAnagrams(words);
        System.out.println("Групи анаграм: " + grouped.values());
    }
}
