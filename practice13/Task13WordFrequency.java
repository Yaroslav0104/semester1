package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task13WordFrequency {
    public static void main(String[] args) {
        String text = "Java це мова і Java це інструмент і Java це круто";
        String[] words = text.toLowerCase().split(" ");

        HashMap<String, Integer> freq = new HashMap<>();
        for (String w : words) {
            freq.put(w, freq.getOrDefault(w, 0) + 1);
        }

        String topWord = null;
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : freq.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                topWord = entry.getKey();
            }
        }

        System.out.println("Таблиця частот: " + freq);
        System.out.println("Найчастіше слово: " + topWord + " (" + maxCount + ")");
    }
}
