package semester1.practice12;

public class TempSensor extends AbstractSensor implements Calibratable{
    public TempSensor(String sensorId, boolean active) {
        super(sensorId, active);
    }

    @Override
    public void calibrate() {
        System.out.println("Calibrated TempSensor: " + getSensorId());
    }
}
