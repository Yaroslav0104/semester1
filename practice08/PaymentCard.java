package semester1.practice08;

public class PaymentCard {
    private String cardHolder;
    protected double balance;

    public PaymentCard(String cardHolder, double balance) {
        this.cardHolder = cardHolder;
        this.balance = balance;
    }

    public boolean pay(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("PaymentCard{holder='%s', balance=%.2f}", cardHolder, balance);
    }
}

class DebitCard extends PaymentCard {
    private double dailyLimit;

    public DebitCard(String cardHolder, double balance, double dailyLimit) {
        super(cardHolder, balance);
        this.dailyLimit = dailyLimit;
    }

    @Override
    public boolean pay(double amount) {
        if (amount > dailyLimit) return false;
        return super.pay(amount);
    }

    @Override
    public String toString() {
        return "DebitCard{" + super.toString() + ", limit=" + dailyLimit + "}";
    }
}

class CashbackPlatinumCard extends DebitCard {
    private double cashbackPercent;
    private double accumulatedCashback;

    public CashbackPlatinumCard(String cardHolder, double balance, double dailyLimit, double cashbackPercent) {
        super(cardHolder, balance, dailyLimit);
        this.cashbackPercent = cashbackPercent;
    }

    @Override
    public boolean pay(double amount) {
        if (super.pay(amount)) {
            accumulatedCashback += amount * (cashbackPercent / 100.0);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("CashbackPlatinumCard{%s, cashback=%.2f}", super.toString(), accumulatedCashback);
    }
}
