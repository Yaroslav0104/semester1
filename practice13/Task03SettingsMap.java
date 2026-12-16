package semester1.practice13;

import java.util.HashMap;

public class Task03SettingsMap {
    public static void main(String[] args) {
        HashMap<String, String> settings = new HashMap<>();
        settings.put("theme", "dark");
        settings.put("lang", "uk");

        String res1 = settings.putIfAbsent("theme", "light");
        String res2 = settings.putIfAbsent("fontSize", "14");
        System.out.println("putIfAbsent(theme): " + res1);
        System.out.println("putIfAbsent(fontSize): " + res2);
        System.out.println("Стан після putIfAbsent: " + settings);

        String rep1 = settings.replace("lang", "en");
        String rep2 = settings.replace("missingKey", "123");
        System.out.println("replace(lang): " + rep1);
        System.out.println("replace(missingKey): " + rep2);
        System.out.println("Стан після replace: " + settings);
    }
}
