package semester1.practice10;

abstract class AbstractBird {
    protected final String species;
    protected double weightKg;

    public AbstractBird(String species, double weightKg) {
        this.species = species;
        this.weightKg = weightKg;
    }

    public abstract String makeSound();
}
interface FlyableUnit {
    double getFlightSpeedKmh();
}

interface SwimmingUnit {
    double getDiveDepthMeters();
}

class Falcon extends AbstractBird implements FlyableUnit {
    private final double speed;

    public Falcon(String species, double weightKg, double speed) {
        super(species, weightKg);
        this.speed = speed;
    }

    @Override
    public String makeSound() { return "Кі-кі-кі!"; }
    @Override
    public double getFlightSpeedKmh() { return speed; }
}

class EmperorPenguin extends AbstractBird implements SwimmingUnit {
    private final double diveDepth;

    public EmperorPenguin(String species, double weightKg, double diveDepth) {
        super(species, weightKg);
        this.diveDepth = diveDepth;
    }

    @Override
    public String makeSound() { return "Трубний крик пінгвіна"; }
    @Override
    public double getDiveDepthMeters() { return diveDepth; }
}

class CargoPlane implements FlyableUnit {
    private final String model;
    private final double speed;

    public CargoPlane(String model, double speed) {
        this.model = model;
        this.speed = speed;
    }

    @Override
    public double getFlightSpeedKmh() { return speed; }
}
