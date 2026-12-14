package semester1.practice12;

public class MotionSensor extends AbstractSensor implements Calibratable{
    public MotionSensor(String sensorId, boolean active) {
        super(sensorId, active);
    }

    @Override
    public void calibrate() {
        System.out.println("Calibrated MotionSensor: " + getSensorId());
    }
}
