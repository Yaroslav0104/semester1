package semester1.practice10;

abstract class IndustrialAsset {
    private final String name;
    protected final double initialCost;
    protected final int usefulLifeYears;

    public IndustrialAsset(String name, double initialCost, int usefulLifeYears) {
        this.name = name;
        this.initialCost = initialCost;
        this.usefulLifeYears = usefulLifeYears;
}
    public String getName() { return name; }
    public abstract double getBookValueAfterYears(int years);
}

class DecliningBalanceAsset extends IndustrialAsset {
    private final double rate;

    public DecliningBalanceAsset(String name, double initialCost, int usefulLifeYears, double rate) {
        super(name, initialCost, usefulLifeYears);
        this.rate = rate;
    }

    @Override
    public double getBookValueAfterYears(int years) {
        return initialCost * Math.pow(1.0 - rate, years);
    }
}
