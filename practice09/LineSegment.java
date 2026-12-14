package semester1.practice09;

public class LineSegment {
    private final Point2D start;
    private final Point2D end;

    public LineSegment(Point2D start, Point2D end) {
        this.start = new Point2D(start.getX(), start.getY());
        this.end = new Point2D(end.getX(), end.getY());
    }

    public double getLength() { return start.distanceTo(end); }

    public Point2D getMidpoint() {
        return new Point2D((start.getX() + end.getX()) / 2.0, (start.getY() + end.getY()) / 2.0);
    }

    @Override
    public String toString() {
        return String.format("Segment[%s -> %s, len=%.2f, mid=%s]", start, end, getLength(), getMidpoint());
    }
}
