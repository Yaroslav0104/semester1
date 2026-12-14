package semester1.practice08;

public class CinemaHall {
    private String hallName;
    protected boolean[][] seats;
    protected double baseTicketPrice;

    public CinemaHall(String hallName, int rows, int cols, double baseTicketPrice) {
        this.hallName = hallName;
        this.seats = new boolean[rows][cols];
        this.baseTicketPrice = baseTicketPrice;
    }

    public void bookSeat(int row, int col) {
        if (row >= 0 && row < seats.length && col >= 0 && col < seats[0].length) {
            seats[row][col] = true;
        }
    }

    public int getOccupiedCount() {
        int count = 0;
        for (boolean[] row : seats) {
            for (boolean s : row) if (s) count++;
        }
        return count;
    }

    public double calculateRevenue() {
        return getOccupiedCount() * baseTicketPrice;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(hallName + " (Виторг: " + calculateRevenue() + " грн)\n");
        for (boolean[] row : seats) {
            for (boolean s : row) sb.append(s ? "[X]" : "[O]");
            sb.append("\n");
        }
        return sb.toString().trim();
    }
}

class VipCinemaHall extends CinemaHall {
    private double complimentaryBarCost;

    public VipCinemaHall(String hallName, int rows, int cols, double baseTicketPrice, double complimentaryBarCost) {
        super(hallName, rows, cols, baseTicketPrice);
        this.complimentaryBarCost = complimentaryBarCost;
    }

    @Override
    public double calculateRevenue() {
        double base = super.calculateRevenue();
        int lastRow = seats.length - 1;
        int vipCount = 0;
        for (boolean s : seats[lastRow]) {
            if (s) vipCount++;
        }
        return base + vipCount * complimentaryBarCost;
    }
}
