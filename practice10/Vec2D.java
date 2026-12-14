package semester1.practice10;

class Vec2D {
    public final double x, y;

    public Vec2D(double x, double y) { this.x = x; this.y = y; }

    @Override
    public String toString() { return String.format("(%.2f; %.2f)", x, y); }
}

