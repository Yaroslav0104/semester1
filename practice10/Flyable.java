package semester1.practice10;

interface Flyable {
    void takeOff();
    double getMaxAltitude();
}
interface Swimmable {
    void dive(double depthMeters);
    double getMaxDepth();
}

interface GpsTrackable {
    String getCoordinates();
}

class AmphibiousRescueDrone implements Flyable, Swimmable, GpsTrackable {
    private final String model;
    private final double maxAlt;
    private final double maxDepth;
    private final String coords;

    public AmphibiousRescueDrone(String model, double maxAlt, double maxDepth, String coords) {
        this.model = model;
        this.maxAlt = maxAlt;
        this.maxDepth = maxDepth;
        this.coords = coords;
    }

    @Override
    public void takeOff() { System.out.println(model + ": зліт у повітря."); }
    @Override
    public double getMaxAltitude() { return maxAlt; }
    @Override
    public void dive(double depthMeters) { System.out.println(model + ": занурення на " + depthMeters + " м."); }
    @Override
    public double getMaxDepth() { return maxDepth; }
    @Override
    public String getCoordinates() { return coords; }
}
