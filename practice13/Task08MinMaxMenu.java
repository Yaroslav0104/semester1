package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task08MinMaxMenu {
    public static void main(String[] args) {
        HashMap<String, Double> menu = new HashMap<>();
        menu.put("Еспресо", 45.0);
        menu.put("Капучино", 65.0);
        menu.put("Чізкейк", 110.0);
        menu.put("Круасан", 70.0);
        menu.put("Сендвіч", 135.0);
        menu.put("Лимонад", 55.0);

        String maxItem = null;
        double maxPrice = Double.NEGATIVE_INFINITY;
        String minItem = null;
        double minPrice = Double.POSITIVE_INFINITY;
        double sum = 0.0;

        for (Map.Entry<String, Double> entry : menu.entrySet()) {
            double price = entry.getValue();
            sum += price;
            if (price > maxPrice) {
                maxPrice = price;
                maxItem = entry.getKey();
            }
            if (price < minPrice) {
                minPrice = price;
                minItem = entry.getKey();
            }
        }

        System.out.println("Найдорожча страва: " + maxItem + " (" + maxPrice + ")");
        System.out.println("Найдешевша страва: " + minItem + " (" + minPrice + ")");
        System.out.println("Середня ціна: " + (sum / menu.size()));
    }
}
