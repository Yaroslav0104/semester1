package semester1.practice09;

public class Polyline {
    private final Point2D[] vertices;
    private int count;

    public Polyline(int capacity) {
        this.vertices = new Point2D[Math.max(2, capacity)];
        this.count = 0;
    }

    public void addVertex(double x, double y) {
        if (count < vertices.length) {
            vertices[count++] = new Point2D(x, y);
        }
    }

    public double getTotalLength() {
        double len = 0.0;
        for (int i = 0; i < count - 1; i++) {
            len += vertices[i].distanceTo(vertices[i + 1]);
        }
        return len;
    }

    public double getClosedPerimeter() {
        if (count < 3) return getTotalLength();
        return getTotalLength() + vertices[count - 1].distanceTo(vertices[0]);
    }

    @Override
    public String toString() {
        return String.format("Polyline{vertices=%d, openLen=%.2f, closedPerim=%.2f}",
                count, getTotalLength(), getClosedPerimeter());
    }
}
