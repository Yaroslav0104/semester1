package semester1.practice09;

public class OrderItem {
    private final String productName;
    private final double unitPrice;
    private int quantity;

    public OrderItem(String productName, double unitPrice, int quantity) {
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getProductName() { return productName; }
    public void addQuantity(int extra) { this.quantity += extra; }
    public double getItemTotal() { return unitPrice * quantity; }

    @Override
    public String toString() {
        return String.format("  - %s: %.2f x %d = %.2f грн", productName, unitPrice, quantity, getItemTotal());
    }
}
