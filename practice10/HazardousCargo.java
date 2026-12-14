package semester1.practice10;

interface HazardousCargo {
    int getHazardClass();
}
interface RefrigeratedCargo {
    double getRequiredTempC();
}

class CargoContainer {
    private final String code;
    public CargoContainer(String code) { this.code = code; }
    public String getCode() { return code; }
}

class ElectronicsContainer extends CargoContainer {
    public ElectronicsContainer(String code) { super(code); }
}

class ChemicalContainer extends CargoContainer implements HazardousCargo {
    private final int hazardClass;
    public ChemicalContainer(String code, int hazardClass) { super(code); this.hazardClass = hazardClass; }
    @Override
    public int getHazardClass() { return hazardClass; }
}

class FrozenFoodContainer extends CargoContainer implements RefrigeratedCargo {
    private final double tempC;
    public FrozenFoodContainer(String code, double tempC) { super(code); this.tempC = tempC; }
    @Override
    public double getRequiredTempC() { return tempC; }
}
