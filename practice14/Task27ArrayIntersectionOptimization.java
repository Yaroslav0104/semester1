package semester1.practice14;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Task27ArrayIntersectionOptimization {
    public static int intersectionNaive(int[] a, int[] b) {
        int count = 0;
        for (int x : a) {
            for (int y : b) {
                if (x == y) {
                    count++;
                    break;
                }
            }
        }
        return count;
    }

    public static int intersectionFast(int[] a, int[] b) {
        Set<Integer> setA = new HashSet<>(a.length * 2);
        for (int x : a) {
            setA.add(x);
        }
        Map<Integer, Boolean> matched = new HashMap<>();
        for (int y : b) {
            if (setA.contains(y)) {
                matched.put(y, Boolean.TRUE);
            }
        }
        return matched.size();
    }

    public static void main(String[] args) {
        int n = 20_000;
        int[] arrA = new int[n];
        int[] arrB = new int[n];
        for (int i = 0; i < n; i++) {
            arrA[i] = i * 2;
            arrB[i] = i * 3;
        }

        long t1Start = System.nanoTime();
        int c1 = intersectionNaive(arrA, arrB);
        long t1 = System.nanoTime() - t1Start;

        long t2Start = System.nanoTime();
        int c2 = intersectionFast(arrA, arrB);
        long t2 = System.nanoTime() - t2Start;

        System.out.printf("Наївний O(n*m): збігів=%d, час=%.2f мс%n", c1, t1 / 1_000_000.0);
        System.out.printf("Оптимізований O(n+m): збігів=%d, час=%.2f мс%n", c2, t2 / 1_000_000.0);
    }
}
