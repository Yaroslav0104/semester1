package semester1.practice10;

abstract class AbstractSmartAppliance {
    private final String room;
    private final String model;
    protected boolean poweredOn;

    public AbstractSmartAppliance(String room, String model) {
        this.room = room;
        this.model = model;
        this.poweredOn = true;
    }

    public abstract double getCurrentWatts();
}

