package semester1.practice12;

import java.util.Objects;

public abstract class FinancialAsset {
    private final String ticker;
    protected double investedAmount;

    protected FinancialAsset(String ticker, double investedAmount) {
        this.ticker = ticker;
        this.investedAmount = investedAmount;
    }

    public String getTicker() {
        return ticker;
    }

    public double getInvestedAmount() {
        return investedAmount;
    }

    public abstract double annualYieldPercent();

    public final double calculateAnnualProfit() {
        return investedAmount * (annualYieldPercent() / 100.0);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FinancialAsset other)) return false;
        return Objects.equals(ticker, other.ticker);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ticker);
    }

    @Override
    public String toString() {
        return ticker + " (invested=" + investedAmount + ", yield=" + annualYieldPercent() + "%, profit=" + String.format("%.2f", calculateAnnualProfit()) + ")";
    }
}
