package semester1.practice09;

public class ShoppingOrder {
    private final OrderItem[] items;
    private int itemCount;

    public ShoppingOrder(int maxItems) {
        this.items = new OrderItem[maxItems];
        this.itemCount = 0;
    }

    public void addItem(String name, double price, int qty) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getProductName().equalsIgnoreCase(name)) {
                items[i].addQuantity(qty);
                return;
            }
        }
        if (itemCount < items.length) {
            items[itemCount++] = new OrderItem(name, price, qty);
        }
    }

    public double calculateGrandTotal() {
        double sum = 0.0;
        for (int i = 0; i < itemCount; i++) sum += items[i].getItemTotal();
        return sum;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ФІСКАЛЬНИЙ ЧЕК:\n");
        for (int i = 0; i < itemCount; i++) sb.append(items[i]).append("\n");
        sb.append(String.format("РАЗОМ ДО СПЛАТИ: %.2f грн", calculateGrandTotal()));
        return sb.toString();
    }
}
