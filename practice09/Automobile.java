package semester1.practice09;

public class Automobile {
    private final String model;
    private double speed;
    private final Engine engine;

    public Automobile(String model, String fuelType, int volumeCc) {
        this.model = model;
        this.speed = 0.0;
        this.engine = new Engine(fuelType, volumeCc);
    }

    public void startEngine() { engine.start(); }

    public void accelerate(double deltaSpeed) {
        if (engine.isStarted() && deltaSpeed > 0) {
            this.speed += deltaSpeed;
            engine.setRpm((int) (800 + speed * 30));
        }
    }

    @Override
    public String toString() {
        return String.format("Automobile{model='%s', speed=%.1f км/год, %s}", model, speed, engine);
    }
}
