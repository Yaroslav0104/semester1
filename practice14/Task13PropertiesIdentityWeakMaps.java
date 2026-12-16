package semester1.practice14;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.WeakHashMap;

public class Task13PropertiesIdentityWeakMaps {
    // У WeakHashMap ключ зберігається через WeakReference: якщо на об'єкт ключа (наприклад, new String("temp"))
    // не залишилося сильних посилань у програмі, Garbage Collector може видалити запис із мапи.
    // Рядковий літерал "temp" інтерналізований у String Pool і залишається досяжним протягом роботи JVM.
    public static void main(String[] args) {
        Properties props = new Properties();
        props.setProperty("db.host", "localhost");
        props.setProperty("db.port", "5432");
        props.setProperty("app.mode", "dev");

        System.out.println("db.host: " + props.getProperty("db.host", "127.0.0.1"));
        System.out.println("db.ssl: " + props.getProperty("db.ssl", "false"));

        String k1 = new String("KEY");
        String k2 = new String("KEY");

        Map<String, String> hashMap = new HashMap<>();
        hashMap.put(k1, "first");
        hashMap.put(k2, "second");

        Map<String, String> identityMap = new IdentityHashMap<>();
        identityMap.put(k1, "first");
        identityMap.put(k2, "second");

        System.out.println("HashMap size (equals): " + hashMap.size());
        System.out.println("IdentityHashMap size (==): " + identityMap.size());

        Map<String, String> weakMap = new WeakHashMap<>();
        String pooledKey = "pooledKey";
        weakMap.put(pooledKey, "stays");
        weakMap.put(new String("tempKey"), "weak");
        System.out.println("WeakHashMap початковий розмір: " + weakMap.size());
    }
}
