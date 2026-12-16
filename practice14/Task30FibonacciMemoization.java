package semester1.practice14;

import java.util.HashMap;
import java.util.Map;

public class Task30FibonacciMemoization {
    static long naiveCalls = 0;
    static long memoCalls = 0;

    public static long fibNaive(int n) {
        naiveCalls++;
        if (n <= 1) {
            return n;
        }
        return fibNaive(n - 1) + fibNaive(n - 2);
    }

    public static long fibMemo(int n, Map<Integer, Long> cache) {
        memoCalls++;
        if (n <= 1) {
            return n;
        }
        if (cache.containsKey(n)) {
            return cache.get(n);
        }
        long val = fibMemo(n - 1, cache) + fibMemo(n - 2, cache);
        cache.put(n, val);
        return val;
    }

    public static void main(String[] args) {
        int n = 35;

        long s1 = System.nanoTime();
        long r1 = fibNaive(n);
        long t1 = System.nanoTime() - s1;

        Map<Integer, Long> cache = new HashMap<>();
        long s2 = System.nanoTime();
        long r2 = fibMemo(n, cache);
        long t2 = System.nanoTime() - s2;

        System.out.printf("Наївна O(2^n): fib(%d)=%d, викликів=%d, час=%.2f мс%n", n, r1, naiveCalls, t1 / 1_000_000.0);
        System.out.printf("Мемоїзація O(n): fib(%d)=%d, викликів=%d, час=%.4f мс%n", n, r2, memoCalls, t2 / 1_000_000.0);
    }
}
