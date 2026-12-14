package semester1.practice09;

abstract class AbstractAsset {
    private final String ticker;
    protected final double investedAmount;

    public AbstractAsset(String ticker, double investedAmount) {
        this.ticker = ticker;
        this.investedAmount = investedAmount;
    }

    public double getInvestedAmount() { return investedAmount; }
    public abstract double calculateAnnualReturn();
}

class GovernmentBond extends AbstractAsset {
    private final double couponPercent;

    public GovernmentBond(String ticker, double investedAmount, double couponPercent) {
        super(ticker, investedAmount);
        this.couponPercent = couponPercent;
    }

    @Override
    public double calculateAnnualReturn() {
        return investedAmount * (couponPercent / 100.0);
    }
}
class DividendStock extends AbstractAsset {
    private final double expectedGrowthPercent;
    private final double taxPercent;

    public DividendStock(String ticker, double investedAmount, double expectedGrowthPercent, double taxPercent) {
        super(ticker, investedAmount);
        this.expectedGrowthPercent = expectedGrowthPercent;
        this.taxPercent = taxPercent;
    }

    @Override
    public double calculateAnnualReturn() {
        double gross = investedAmount * (expectedGrowthPercent / 100.0);
        return gross * (1.0 - taxPercent / 100.0);
    }
}
