package semester1.practice08;

public class StandardTransfer {
    protected double amount;

    public StandardTransfer(double amount) {
        this.amount = amount;
    }

    public double getFee() { return amount * 0.01; }
    public double getTotalWithFee() { return amount + getFee(); }

    @Override
    public String toString() {
        return String.format("Transfer{amount=%.2f, fee=%.2f, total=%.2f}", amount, getFee(), getTotalWithFee());
    }
}

class InternationalTransfer extends StandardTransfer {
    private String countryCode;
    private static final double SWIFT_FEE = 15.0;

    public InternationalTransfer(double amount, String countryCode) {
        super(amount);
        this.countryCode = countryCode;
    }

    @Override
    public double getFee() {
        return super.getFee() * 2 + SWIFT_FEE;
    }

    @Override
    public String toString() {
        return "InternationalTransfer{country='" + countryCode + "', " + super.toString() + "}";
    }
}
