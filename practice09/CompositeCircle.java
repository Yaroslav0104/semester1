package semester1.practice09;

public class CompositeCircle {
    private final Point2D center;
    private final double radius;

    public CompositeCircle(double centerX, double centerY, double radius) {
        this.center = new Point2D(centerX, centerY);
        this.radius = (radius > 0) ? radius : 1.0;
    }

    public boolean containsPoint(Point2D p) {
        return p != null && center.distanceTo(p) <= radius;
    }

    @Override
    public String toString() {
        return String.format("CompositeCircle{center=%s, r=%.2f}", center, radius);
    }
}
