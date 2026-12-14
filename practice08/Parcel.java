package semester1.practice08;

public class Parcel {
    private String trackingCode;
    private double weightKg;

    public Parcel(String trackingCode, double weightKg) {
        this.trackingCode = trackingCode;
        this.weightKg = weightKg;
    }

    public double calculateShippingCost() {
        return 50.0 + weightKg * 12.0;
    }

    @Override
    public String toString() {
        return String.format("Parcel{code='%s', weight=%.1fкг, cost=%.2f грн}",
                trackingCode, weightKg, calculateShippingCost());
    }
}

class FragileParcel extends Parcel {
    private boolean requiresWoodenBox;
    private double insuranceValue;

    public FragileParcel(String trackingCode, double weightKg, boolean requiresWoodenBox, double insuranceValue) {
        super(trackingCode, weightKg);
        this.requiresWoodenBox = requiresWoodenBox;
        this.insuranceValue = insuranceValue;
    }

    @Override
    public double calculateShippingCost() {
        double cost = super.calculateShippingCost() + insuranceValue * 0.015;
        if (requiresWoodenBox) cost += 120.0;
        return cost;
    }

    @Override
    public String toString() {
        return "FragileParcel{" + super.toString() + ", woodenBox=" + requiresWoodenBox + "}";
    }
}
