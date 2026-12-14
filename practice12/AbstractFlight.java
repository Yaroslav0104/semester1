package semester1.practice12;

import java.util.Objects;

public abstract class AbstractFlight {
    private final String flightCode;
    private final int delayMinutes;

    protected AbstractFlight(String flightCode, int delayMinutes) {
        this.flightCode = flightCode;
        this.delayMinutes = delayMinutes;
    }

    public String getFlightCode() {
        return flightCode;
    }

    public int getDelayMinutes() {
        return delayMinutes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AbstractFlight other)) return false;
        return Objects.equals(flightCode, other.flightCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(flightCode);
    }

    @Override
    public String toString() {
        return flightCode + " (delay=" + delayMinutes + "m)";
    }
}
