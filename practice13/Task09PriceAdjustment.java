package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task09PriceAdjustment {
    public static void applyPercentChange(HashMap<String, Double> prices, double percent) {
        double factor = 1.0 + percent / 100.0;
        for (Map.Entry<String, Double> entry : prices.entrySet()) {
            entry.setValue(entry.getValue() * factor);
        }
    }

    public static void main(String[] args) {
        HashMap<String, Double> prices = new HashMap<>();
        prices.put("Мишка", 1000.0);
        prices.put("Клавіатура", 2500.0);
        prices.put("Монітор", 8000.0);
        prices.put("Навушники", 1500.0);
        prices.put("Килимок", 500.0);

        applyPercentChange(prices, 10.0);
        System.out.println("Після +10%: " + prices);

        applyPercentChange(prices, -5.0);
        System.out.println("Після -5%: " + prices);
    }
}
