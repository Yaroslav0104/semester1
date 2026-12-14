package semester1.practice12;

public class DomesticFlight extends AbstractFlight{
    private final String destinationCity;

    public DomesticFlight(String flightCode, int delayMinutes, String destinationCity) {
        super(flightCode, delayMinutes);
        this.destinationCity = destinationCity;
    }

    public String getDestinationCity() {
        return destinationCity;
    }
}
