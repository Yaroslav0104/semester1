package semester1.practice12;

public class InternationalCharterFlight extends AbstractFlight implements InternationalFlight{
    private final String destinationCountry;

    public InternationalCharterFlight(String flightCode, int delayMinutes, String destinationCountry) {
        super(flightCode, delayMinutes);
        this.destinationCountry = destinationCountry;
    }

    @Override
    public String getDestinationCountry() {
        return destinationCountry;
    }
}
