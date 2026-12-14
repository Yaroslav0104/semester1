package semester1.practice10;

interface Tradable {
    boolean buy(int qty);
    boolean sell(int qty);
}

interface DividendPaying {
    double calculateAnnualDividend();
}

class TechGrowthStock extends AbstractFinancialInstrument implements Tradable {
    private final double pricePerShare;

    public TechGrowthStock(String ticker, int quantity, double pricePerShare) {
        super(ticker, quantity);
        this.pricePerShare = pricePerShare;
    }

    @Override
    public double getMarketValueUah() { return quantity * pricePerShare; }
    @Override
    public boolean buy(int qty) { if (qty > 0) { quantity += qty; return true; } return false; }
    @Override
    public boolean sell(int qty) { if (qty > 0 && quantity >= qty) { quantity -= qty; return true; } return false; }
}

class BlueChipStock extends TechGrowthStock implements DividendPaying {
    private final double dividendYield;

    public BlueChipStock(String ticker, int quantity, double pricePerShare, double dividendYield) {
        super(ticker, quantity, pricePerShare);
        this.dividendYield = dividendYield;
    }

    @Override
    public double calculateAnnualDividend() { return getMarketValueUah() * dividendYield; }
}

class FixedTermDeposit extends AbstractFinancialInstrument implements DividendPaying {
    private final double principal;
    private final double annualRate;

    public FixedTermDeposit(String ticker, double principal, double annualRate) {
        super(ticker, 1);
        this.principal = principal;
        this.annualRate = annualRate;
    }

    @Override
    public double getMarketValueUah() { return principal; }
    @Override
    public double calculateAnnualDividend() { return principal * annualRate; }
}
