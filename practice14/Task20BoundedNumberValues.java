package semester1.practice14;

import java.util.HashMap;
import java.util.Map;

public class Task20BoundedNumberValues {
    public static <K, V extends Number> double sumValues(Map<K, V> map) {
        double sum = 0.0;
        for (V val : map.values()) {
            if (val != null) {
                sum += val.doubleValue();
            }
        }
        return sum;
    }

    public static <K, V extends Number> K findKeyWithMaxValue(Map<K, V> map) {
        K bestKey = null;
        double maxVal = Double.NEGATIVE_INFINITY;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                double v = entry.getValue().doubleValue();
                if (v > maxVal) {
                    maxVal = v;
                    bestKey = entry.getKey();
                }
            }
        }
        return bestKey;
    }

    public static void main(String[] args) {
        Map<String, Integer> unitsSold = new HashMap<>();
        unitsSold.put("Книга", 45);
        unitsSold.put("Зошит", 120);
        unitsSold.put("Ручка", 80);

        System.out.println("Сума продажів (шт.): " + sumValues(unitsSold));
        System.out.println("Лідер продажів (шт.): " + findKeyWithMaxValue(unitsSold));

        Map<Integer, Double> txAmounts = new HashMap<>();
        txAmounts.put(101, 1540.50);
        txAmounts.put(102, 4290.00);
        txAmounts.put(103, 980.25);

        System.out.println("Сума транзакцій (грн): " + sumValues(txAmounts));
        System.out.println("Найбільша транзакція ID: " + findKeyWithMaxValue(txAmounts));
    }
}
