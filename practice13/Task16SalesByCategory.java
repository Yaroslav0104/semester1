package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task16SalesByCategory {
    public static void main(String[] args) {
        String[] categories = {"Їжа", "Техніка", "Їжа", "Одяг", "Техніка", "Їжа"};
        double[] amounts = {250.0, 12000.0, 180.5, 1500.0, 4500.0, 320.0};

        HashMap<String, Double> totalByCategory = new HashMap<>();
        for (int i = 0; i < categories.length; i++) {
            String cat = categories[i];
            totalByCategory.put(cat, totalByCategory.getOrDefault(cat, 0.0) + amounts[i]);
        }

        String topCategory = null;
        double maxSpent = Double.NEGATIVE_INFINITY;
        for (Map.Entry<String, Double> entry : totalByCategory.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
            if (entry.getValue() > maxSpent) {
                maxSpent = entry.getValue();
                topCategory = entry.getKey();
            }
        }

        System.out.println("Найбільші витрати у категорії: " + topCategory + " (" + maxSpent + ")");
    }
}
