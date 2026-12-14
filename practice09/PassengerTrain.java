package semester1.practice09;

public class PassengerTrain {
    private final String route;
    private final TrainCarriage[] carriages;
    private int carriageCount;

    public PassengerTrain(String route, int maxCarriages) {
        this.route = route;
        this.carriages = new TrainCarriage[maxCarriages];
        this.carriageCount = 0;
    }

    public void attachCarriage(TrainCarriage c) {
        if (c != null && carriageCount < carriages.length) carriages[carriageCount++] = c;
    }

    public int getTotalFreeSeats() {
        int free = 0;
        for (int i = 0; i < carriageCount; i++) free += carriages[i].getFreeSeats();
        return free;
    }

    public boolean bookTicketsInCarriage(int carriageNumber, int seatsToBook) {
        for (int i = 0; i < carriageCount; i++) {
            if (carriages[i].getCarriageNumber() == carriageNumber) {
                return carriages[i].bookSeats(seatsToBook);
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Train['" + route + "', вагонів=" + carriageCount + ", вільних місць=" + getTotalFreeSeats() + "]";
    }
}
