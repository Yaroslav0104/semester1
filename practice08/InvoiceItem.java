package semester1.practice08;

public class InvoiceItem {
    private String description;
    private int quantity;
    private double unitPrice;
    private double discountPercent;

    public InvoiceItem(String description, int quantity, double unitPrice, double discountPercent) {
        this.description = description;
        this.quantity = Math.max(1, quantity);
        this.unitPrice = Math.max(0.0, unitPrice);
        this.discountPercent = (discountPercent >= 0 && discountPercent <= 50) ? discountPercent : 0.0;
    }

    public double getFinalAmount() {
        return quantity * unitPrice * (1.0 - discountPercent / 100.0);
    }

    @Override
    public String toString() {
        return String.format("%s x%d (знижка %.1f%%) = %.2f грн",
                description, quantity, discountPercent, getFinalAmount());
    }
}
