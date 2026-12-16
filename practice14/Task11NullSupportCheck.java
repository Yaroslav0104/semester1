package semester1.practice14;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

public class Task11NullSupportCheck {
    public static void testNullSupport() {
        Map<String, String> hashMap = new HashMap<>();
        hashMap.put(null, "nullKeyVal");
        hashMap.put("k1", null);
        System.out.println("HashMap: null-ключ дозволено, null-значення дозволено");

        Map<String, String> treeMap = new TreeMap<>();
        try {
            treeMap.put(null, "val");
        } catch (NullPointerException e) {
            System.out.println("TreeMap: null-ключ кидає NullPointerException");
        }
        treeMap.put("k1", null);
        System.out.println("TreeMap: null-значення дозволено");

        EnumMap<OrderStatus, String> enumMap = new EnumMap<>(OrderStatus.class);
        try {
            enumMap.put(null, "val");
        } catch (NullPointerException e) {
            System.out.println("EnumMap: null-ключ кидає NullPointerException");
        }
        enumMap.put(OrderStatus.NEW, null);
        System.out.println("EnumMap: null-значення дозволено");

        ConcurrentHashMap<String, String> chm = new ConcurrentHashMap<>();
        try {
            chm.put(null, "val");
        } catch (NullPointerException e) {
            System.out.println("ConcurrentHashMap: null-ключ кидає NullPointerException");
        }
        try {
            chm.put("k1", null);
        } catch (NullPointerException e) {
            System.out.println("ConcurrentHashMap: null-значення кидає NullPointerException");
        }
    }

    public static void main(String[] args) {
        testNullSupport();
    }
}
