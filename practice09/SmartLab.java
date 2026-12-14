package semester1.practice09;

public class SmartLab {
    private final EmergencySiren siren;
    private final AbstractSensor[] sensors;
    private int sensorCount;

    public SmartLab(int maxSensors) {
        this.siren = new EmergencySiren();
        this.sensors = new AbstractSensor[maxSensors];
        this.sensorCount = 0;
    }

    public void addSensor(AbstractSensor s) {
        if (s != null && sensorCount < sensors.length) sensors[sensorCount++] = s;
    }

    public void runDiagnostics() {
        for (int i = 0; i < sensorCount; i++) {
            if (sensors[i].isAlarmTriggered()) {
                siren.activate();
            }
        }
    }

    @Override
    public String toString() {
        return "SmartLab{sensors=" + sensorCount + ", sirenSounding=" + siren.isSounding() + "}";
    }
}
