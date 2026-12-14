package semester1.practice12;

public class GovernmentBond extends FinancialAsset{
    private final double couponRate;

    public GovernmentBond(String ticker, double investedAmount, double couponRate) {
        super(ticker, investedAmount);
        this.couponRate = couponRate;
    }

    @Override
    public double annualYieldPercent() {
        return couponRate;
    }
}
