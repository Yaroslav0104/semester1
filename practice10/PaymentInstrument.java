package semester1.practice10;

abstract class PaymentInstrument {
    private final String payerName;

    public PaymentInstrument(String payerName) { this.payerName = payerName; }
    public String getPayerName() { return payerName; }
    public abstract double calculateFee(double amount);

    public double processPayment(double amount) {
        return amount + calculateFee(amount);
    }
}

class BankCardInstrument extends PaymentInstrument {
    private final double percentRate;
    private final double fixedFee;

    public BankCardInstrument(String payerName, double percentRate, double fixedFee) {
        super(payerName);
        this.percentRate = percentRate;
        this.fixedFee = fixedFee;
    }

    @Override
    public double calculateFee(double amount) { return amount * (percentRate / 100.0) + fixedFee; }
}

class CryptoTokenInstrument extends PaymentInstrument {
    private final double gasFeeUah;

    public CryptoTokenInstrument(String payerName, double gasFeeUah) {
        super(payerName);
        this.gasFeeUah = gasFeeUah;
    }

    @Override
    public double calculateFee(double amount) { return gasFeeUah; }
}

class IbanDirectInstrument extends PaymentInstrument {
    public IbanDirectInstrument(String payerName) { super(payerName); }

    @Override
    public double calculateFee(double amount) { return (amount <= 50000.0) ? 0.0 : amount * 0.005; }
}

