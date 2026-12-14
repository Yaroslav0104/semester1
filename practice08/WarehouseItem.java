package semester1.practice08;

public class WarehouseItem {
    private String name;
    private int quantity;
    private double[] priceHistory;

    public WarehouseItem(String name, int quantity, double[] priceHistory) {
        this.name = name;
        this.quantity = quantity;
        this.priceHistory = priceHistory;
    }

    public double getAveragePurchasePrice() {
        if (priceHistory.length == 0) return 0;
        double sum = 0;
        for (double p : priceHistory) sum += p;
        return sum / priceHistory.length;
    }

    @Override
    public String toString() {
        return String.format("WarehouseItem{name='%s', qty=%d, avgPrice=%.2f}",
                name, quantity, getAveragePurchasePrice());
    }
}

class DiscountedWarehouseItem extends WarehouseItem {
    private String markdownReason;
    private double discountPercent;

    public DiscountedWarehouseItem(String name, int quantity, double[] priceHistory, String markdownReason, double discountPercent) {
        super(name, quantity, priceHistory);
        this.markdownReason = markdownReason;
        this.discountPercent = discountPercent;
    }

    public double getSalePrice() {
        return getAveragePurchasePrice() * (1.0 - discountPercent / 100.0);
    }

    @Override
    public String toString() {
        return String.format("Discounted{%s, reason='%s', salePrice=%.2f}",
                super.toString(), markdownReason, getSalePrice());
    }
}
