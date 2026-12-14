package semester1.practice12;

import java.util.Objects;

public final class TradeOrder {
    private final String orderId;
    private final String pair;
    private final double price;
    private final double volume;

    public TradeOrder(String orderId, String pair, double price, double volume) {
        this.orderId = orderId;
        this.pair = pair;
        this.price = price;
        this.volume = volume;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getPair() {
        return pair;
    }

    public double getPrice() {
        return price;
    }

    public double getVolume() {
        return volume;
    }

    public double liquidity() {
        return price * volume;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TradeOrder other)) return false;
        return Objects.equals(orderId, other.orderId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId);
    }

    @Override
    public String toString() {
        return orderId + " [" + pair + "] price=" + price + ", vol=" + volume;
    }
}
