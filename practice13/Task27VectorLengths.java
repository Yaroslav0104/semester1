package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

class Vector2D {
    private double x;
    private double y;

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double length() {
        return Math.hypot(x, y);
    }
}

public class Task27VectorLengths {
    public static void main(String[] args) {
        HashMap<String, Vector2D> vectors = new HashMap<>();
        vectors.put("v1", new Vector2D(3.0, 4.0));
        vectors.put("v2", new Vector2D(1.0, 2.0));
        vectors.put("v3", new Vector2D(6.0, 8.0));
        vectors.put("v4", new Vector2D(2.0, 2.0));
        vectors.put("v5", new Vector2D(0.0, 5.0));

        HashMap<String, Double> lengths = new HashMap<>();
        String longestKey = null;
        double maxLen = -1.0;

        for (Map.Entry<String, Vector2D> entry : vectors.entrySet()) {
            double len = entry.getValue().length();
            lengths.put(entry.getKey(), len);
            if (len > maxLen) {
                maxLen = len;
                longestKey = entry.getKey();
            }
        }

        System.out.println("Довжини векторів: " + lengths);
        System.out.println("Найдовший вектор: " + longestKey + " (" + maxLen + ")");
    }
}
