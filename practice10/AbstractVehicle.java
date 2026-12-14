package semester1.practice10;

abstract class AbstractVehicle {
    private final String plateNumber;
    protected double mileageKm;

    public AbstractVehicle(String plateNumber, double mileageKm) {
        this.plateNumber = plateNumber;
        this.mileageKm = mileageKm;
    }

    public String getPlateNumber() { return plateNumber; }
}
interface CargoCarrier {
    double getMaxPayloadTons();
}

interface PassengerCarrier {
    int getSeatCount();
}

interface ElectricPowered {
    double getBatteryCapacityKwh();
}

class ElectricCityBus extends AbstractVehicle implements PassengerCarrier, ElectricPowered {
    private final int seats;
    private final double batteryKwh;

    public ElectricCityBus(String plateNumber, double mileageKm, int seats, double batteryKwh) {
        super(plateNumber, mileageKm);
        this.seats = seats;
        this.batteryKwh = batteryKwh;
    }

    @Override
    public int getSeatCount() { return seats; }
    @Override
    public double getBatteryCapacityKwh() { return batteryKwh; }
}

class DieselDumpTruck extends AbstractVehicle implements CargoCarrier {
    private final double payloadTons;

    public DieselDumpTruck(String plateNumber, double mileageKm, double payloadTons) {
        super(plateNumber, mileageKm);
        this.payloadTons = payloadTons;
    }

    @Override
    public double getMaxPayloadTons() { return payloadTons; }
}

class CargoPassengerVan extends AbstractVehicle implements CargoCarrier, PassengerCarrier {
    private final double payloadTons;
    private final int seats;

    public CargoPassengerVan(String plateNumber, double mileageKm, double payloadTons, int seats) {
        super(plateNumber, mileageKm);
        this.payloadTons = payloadTons;
        this.seats = seats;
    }

    @Override
    public double getMaxPayloadTons() { return payloadTons; }
    @Override
    public int getSeatCount() { return seats; }
}
