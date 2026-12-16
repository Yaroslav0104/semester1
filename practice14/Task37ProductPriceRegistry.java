package semester1.practice14;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class Task37ProductPriceRegistry {
    private final Map<String, Double> productPrices = new HashMap<>();
    private final NavigableMap<Double, List<String>> priceIndex = new TreeMap<>();

    public void addProduct(String sku, double price) {
        productPrices.put(sku, price);
        priceIndex.computeIfAbsent(price, k -> new ArrayList<>()).add(sku);
    }

    public Double getPriceBySku(String sku) {
        return productPrices.get(sku);
    }

    public NavigableMap<Double, List<String>> getProductsInRange(double minPrice, double maxPrice) {
        return new TreeMap<>(priceIndex.subMap(minPrice, true, maxPrice, true));
    }

    public static void main(String[] args) {
        Task37ProductPriceRegistry registry = new Task37ProductPriceRegistry();
        registry.addProduct("SKU-1", 250.0);
        registry.addProduct("SKU-2", 750.0);
        registry.addProduct("SKU-3", 1200.0);
        registry.addProduct("SKU-4", 750.0);
        registry.addProduct("SKU-5", 3200.0);
        registry.addProduct("SKU-6", 1500.0);

        System.out.println("Ціна SKU-3 (O(1)): " + registry.getPriceBySku("SKU-3"));
        System.out.println("Товари у діапазоні 500..1500 грн (O(log n)): " + registry.getProductsInRange(500.0, 1500.0));
    }
}
