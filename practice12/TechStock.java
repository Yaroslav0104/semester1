package semester1.practice12;

public class TechStock extends FinancialAsset{
    private final double expectedGrowthPercent;

    public TechStock(String ticker, double investedAmount, double expectedGrowthPercent) {
        super(ticker, investedAmount);
        this.expectedGrowthPercent = expectedGrowthPercent;
    }

    @Override
    public double annualYieldPercent() {
        return expectedGrowthPercent;
    }
}
