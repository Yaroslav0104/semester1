package semester1.practice13;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

class Product {
    private String sku;
    private String name;
    private double price;

    public Product(String sku, String name, double price) {
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return sku + " (" + name + ", " + price + ")";
    }
}

class StoreCatalog {
    private HashMap<String, Product> productsBySku = new HashMap<>();

    public boolean addProduct(Product p) {
        if (p == null || productsBySku.containsKey(p.getSku())) {
            return false;
        }
        productsBySku.put(p.getSku(), p);
        return true;
    }

    public Product findBySku(String sku) {
        return productsBySku.get(sku);
    }

    public void removeExpensive(double maxPrice) {
        var it = productsBySku.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Product> entry = it.next();
            if (entry.getValue().getPrice() > maxPrice) {
                it.remove();
            }
        }
    }

    public double getAveragePrice() {
        if (productsBySku.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Product p : productsBySku.values()) {
            sum += p.getPrice();
        }
        return sum / productsBySku.size();
    }
}

public class Task22StoreCatalogDemo {
    public static void main(String[] args) {
        StoreCatalog catalog = new StoreCatalog();
        catalog.addProduct(new Product("A1", "Книга", 350.0));
        catalog.addProduct(new Product("A2", "Смартфон", 15000.0));
        catalog.addProduct(new Product("A3", "Зошит", 45.0));

        System.out.println("Пошук A2: " + catalog.findBySku("A2"));
        catalog.removeExpensive(1000.0);
        System.out.println("Середня ціна після видалення дорогих: " + catalog.getAveragePrice());
    }
}
