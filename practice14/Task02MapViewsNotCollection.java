package semester1.practice14;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class Task02MapViewsNotCollection {
    public static void main(String[] args) {
        LinkedHashMap<String, Double> prices = new LinkedHashMap<>();
        prices.put("Ноутбук", 32000.0);
        prices.put("Мишка", 1100.0);
        prices.put("Клавіатура", 2400.0);
        prices.put("Монітор", 9500.0);
        prices.put("Кабель", 350.0);

        System.out.println("Товари (keySet): " + prices.keySet());

        double total = 0.0;
        Collection<Double> priceValues = prices.values();
        for (double p : priceValues) {
            total += p;
        }
        System.out.println("Сумарна вартість (values): " + total);

        String maxItem = null;
        double maxPrice = Double.NEGATIVE_INFINITY;
        for (Map.Entry<String, Double> entry : prices.entrySet()) {
            if (entry.getValue() > maxPrice) {
                maxPrice = entry.getValue();
                maxItem = entry.getKey();
            }
        }
        System.out.println("Найдорожчий товар (entrySet): " + maxItem + " (" + maxPrice + ")");

        boolean isMap = ((Object) prices) instanceof Map;
        boolean isCollection = ((Object) prices) instanceof Collection;
        System.out.println("instanceof Map: " + isMap + ", instanceof Collection: " + isCollection);
    }
}
