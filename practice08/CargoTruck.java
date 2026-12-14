package semester1.practice08;

public class CargoTruck extends Vehicle{
    private double maxLoadTons;

    public CargoTruck(String brand, int maxSpeed, double fuelTankCapacity, double maxLoadTons) {
        super(brand, maxSpeed, fuelTankCapacity);
        this.maxLoadTons = maxLoadTons;
    }

    public double calculateLoadedConsumption() {
        return 25.0 + maxLoadTons * 0.8;
    }

    @Override
    public String toString() {
        return "CargoTruck{" + super.toString() + ", load=" + maxLoadTons + "т, витрата=" + calculateLoadedConsumption() + "л/100км}";
    }
}
