package semester1.practice10;

interface PowerProducer {
    double produceMw();
}
interface WeatherDependent {
    void updateWeatherCondition(double factor);
}

abstract class AbstractPowerStation implements PowerProducer {
    private final String stationId;

    public AbstractPowerStation(String stationId) { this.stationId = stationId; }

    public final double getNetOutputMw() {
        return produceMw() * 0.95; // 5% втрат у мережі
    }
}

class NuclearStation extends AbstractPowerStation {
    private final double nominalMw;

    public NuclearStation(String stationId, double nominalMw) {
        super(stationId);
        this.nominalMw = nominalMw;
    }

    @Override
    public double produceMw() { return nominalMw; }
}

class SolarFarmStation extends AbstractPowerStation implements WeatherDependent {
    private final double peakMw;
    private double weatherFactor = 1.0;

    public SolarFarmStation(String stationId, double peakMw) {
        super(stationId);
        this.peakMw = peakMw;
    }

    @Override
    public void updateWeatherCondition(double factor) { this.weatherFactor = factor; }
    @Override
    public double produceMw() { return peakMw * weatherFactor; }
}

class HydroDamStation extends AbstractPowerStation implements WeatherDependent {
    private final double maxMw;
    private double waterLevelFactor = 1.0;

    public HydroDamStation(String stationId, double maxMw) {
        super(stationId);
        this.maxMw = maxMw;
    }

    @Override
    public void updateWeatherCondition(double factor) { this.waterLevelFactor = factor; }
    @Override
    public double produceMw() { return maxMw * waterLevelFactor; }
}

class SmartGridController {
    public double calculateGridOutput(PowerProducer[] stations, double weatherFactor) {
        double totalNet = 0;
        for (PowerProducer pp : stations) {
            if (pp instanceof WeatherDependent wd) {
                wd.updateWeatherCondition(weatherFactor);
            }
            if (pp instanceof AbstractPowerStation aps) {
                totalNet += aps.getNetOutputMw();
            } else {
                totalNet += pp.produceMw();
            }
        }
        return totalNet;
    }
}
