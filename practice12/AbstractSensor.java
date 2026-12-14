package semester1.practice12;

import java.util.Objects;

public abstract class AbstractSensor {
    private final String sensorId;
    private boolean active;

    protected AbstractSensor(String sensorId, boolean active) {
        this.sensorId = sensorId;
        this.active = active;
    }

    public String getSensorId() {
        return sensorId;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AbstractSensor other)) return false;
        return Objects.equals(sensorId, other.sensorId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sensorId);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" + sensorId + ", active=" + active + ")";
    }
}
