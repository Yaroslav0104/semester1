package semester1.practice13;

import java.util.HashMap;

public class Task04MiniTranslator {
    public static String translate(HashMap<String, String> dict, String word) {
        if (word == null) {
            return "Невідомо";
        }
        String normalized = word.trim().toLowerCase();
        return dict.getOrDefault(normalized, "Переклад не знайдено");
    }

    public static void main(String[] args) {
        HashMap<String, String> dict = new HashMap<>();
        dict.put("apple", "яблуко");
        dict.put("book", "книга");
        dict.put("water", "вода");
        dict.put("house", "будинок");
        dict.put("sun", "сонце");
        dict.put("code", "код");

        System.out.println(translate(dict, "Apple"));
        System.out.println(translate(dict, "  BOOK  "));
        System.out.println(translate(dict, "unknown"));
        System.out.println(translate(dict, null));
    }
}
