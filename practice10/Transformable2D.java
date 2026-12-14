package semester1.practice10;

interface Transformable2D {
    void translate(double dx, double dy);
    void scale(double factor);
}
class BoundingBox implements Transformable2D {
    private double x, y, w, h;

    public BoundingBox(double x, double y, double w, double h) {
        this.x = x; this.y = y; this.w = w; this.h = h;
    }

    @Override
    public void translate(double dx, double dy) { x += dx; y += dy; }
    @Override
    public void scale(double factor) { w *= factor; h *= factor; }
    @Override
    public String toString() { return String.format("Box[(%.1f, %.1f), %.1fx%.1f]", x, y, w, h); }
}

class CircleRegion implements Transformable2D {
    private double x, y, r;

    public CircleRegion(double x, double y, double r) {
        this.x = x; this.y = y; this.r = r;
    }

    @Override
    public void translate(double dx, double dy) { x += dx; y += dy; }
    @Override
    public void scale(double factor) { r *= factor; }
    @Override
    public String toString() { return String.format("Circle[(%.1f, %.1f), r=%.1f]", x, y, r); }
}
