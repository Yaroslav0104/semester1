package semester1.practice09;

public class TrainCarriage {
    private final int carriageNumber;
    private final String type;
    private final int totalSeats;
    private int occupiedSeats;

    public TrainCarriage(int carriageNumber, String type, int totalSeats) {
        this.carriageNumber = carriageNumber;
        this.type = type;
        this.totalSeats = totalSeats;
        this.occupiedSeats = 0;
    }

    public int getCarriageNumber() { return carriageNumber; }
    public int getFreeSeats() { return totalSeats - occupiedSeats; }

    public boolean bookSeats(int count) {
        if (count > 0 && getFreeSeats() >= count) {
            occupiedSeats += count;
            return true;
        }
        return false;
    }
}
