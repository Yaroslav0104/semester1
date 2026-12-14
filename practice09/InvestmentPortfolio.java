package semester1.practice09;

public class InvestmentPortfolio {
    private final String investorName;
    private final AbstractAsset[] assets;
    private int assetCount;

    public InvestmentPortfolio(String investorName, int maxAssets) {
        this.investorName = investorName;
        this.assets = new AbstractAsset[maxAssets];
        this.assetCount = 0;
    }

    public void addAsset(AbstractAsset a) {
        if (a != null && assetCount < assets.length) assets[assetCount++] = a;
    }

    public double getTotalValue() {
        double sum = 0;
        for (int i = 0; i < assetCount; i++) sum += assets[i].getInvestedAmount();
        return sum;
    }

    public double getTotalAnnualProfit() {
        double sum = 0;
        for (int i = 0; i < assetCount; i++) sum += assets[i].calculateAnnualReturn();
        return sum;
    }

    @Override
    public String toString() {
        return String.format("Portfolio[%s]: капітал=%.2f грн, очікуваний дохід/рік=%.2f грн",
                investorName, getTotalValue(), getTotalAnnualProfit());
    }
}
