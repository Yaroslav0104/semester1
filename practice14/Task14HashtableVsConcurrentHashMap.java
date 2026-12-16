package semester1.practice14;

import java.util.Hashtable;
import java.util.concurrent.ConcurrentHashMap;

public class Task14HashtableVsConcurrentHashMap {
    // ConcurrentHashMap є сучасним стандартом замість застарілого Hashtable:
    // Hashtable блокує всю таблицю на кожному методі (synchronized), тоді як ConcurrentHashMap
    // використовує CAS-операції та тонке блокування окремих бакетів, забезпечуючи кращу масштабованість.
    public static void main(String[] args) {
        Hashtable<String, Integer> hashtable = new Hashtable<>();
        ConcurrentHashMap<String, Integer> concurrentMap = new ConcurrentHashMap<>();

        try {
            hashtable.put(null, 1);
        } catch (NullPointerException e) {
            System.out.println("Hashtable не допускає null-ключ");
        }

        try {
            concurrentMap.put("a", null);
        } catch (NullPointerException e) {
            System.out.println("ConcurrentHashMap не допускає null-значення");
        }

        int iterations = 100_000;

        long startHt = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            String key = "k" + (i % 1000);
            hashtable.put(key, i);
            hashtable.get(key);
        }
        long elapsedHt = System.nanoTime() - startHt;

        long startChm = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            String key = "k" + (i % 1000);
            concurrentMap.put(key, i);
            concurrentMap.get(key);
        }
        long elapsedChm = System.nanoTime() - startChm;

        System.out.printf("Hashtable: %.2f мс, ConcurrentHashMap: %.2f мс%n",
                elapsedHt / 1_000_000.0, elapsedChm / 1_000_000.0);
    }
}
