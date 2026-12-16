package semester1.practice14;

import java.util.LinkedHashMap;
import java.util.Map;

public class Task03LinkedHashMapAccessOrder {
    public static void main(String[] args) {
        Map<String, String> accessMap = new LinkedHashMap<>(16, 0.75f, true);
        accessMap.put("home", "Головна");
        accessMap.put("catalog", "Каталог");
        accessMap.put("cart", "Кошик");
        accessMap.put("profile", "Профіль");

        System.out.println("Початковий порядок ключів: " + accessMap.keySet());

        accessMap.get("home");
        accessMap.get("catalog");

        System.out.println("Порядок після get(home) і get(catalog): " + accessMap.keySet());
    }
}
