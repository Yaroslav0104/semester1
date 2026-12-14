package semester1.practice08;

public class Coffee {
    private String roastType;
    private int volumeMl;
    private double basePrice;

    public Coffee(String roastType, int volumeMl, double basePrice) {
        this.roastType = roastType;
        this.volumeMl = volumeMl;
        this.basePrice = basePrice;
    }

    public double calculatePrice() { return basePrice; }
    public int calculateCalories() { return volumeMl / 10; }

    @Override
    public String toString() {
        return String.format("Coffee{roast='%s', %dмл, ціна=%.2f грн, %d ккал}",
                roastType, volumeMl, calculatePrice(), calculateCalories());
    }
}

class LatteWithAddons extends Coffee {
    private String milkType;
    private int syrupPumps;

    public LatteWithAddons(String roastType, int volumeMl, double basePrice, String milkType, int syrupPumps) {
        super(roastType, volumeMl, basePrice);
        this.milkType = milkType;
        this.syrupPumps = syrupPumps;
    }

    @Override
    public double calculatePrice() {
        double milkExtra = !milkType.equalsIgnoreCase("Звичайне") ? 20.0 : 0.0;
        return super.calculatePrice() + milkExtra + syrupPumps * 12.0;
    }

    @Override
    public int calculateCalories() {
        return super.calculateCalories() + 90 + syrupPumps * 25;
    }

    @Override
    public String toString() {
        return "Latte{" + super.toString() + ", молоко='" + milkType + "', сироп=" + syrupPumps + " порц.}";
    }
}
