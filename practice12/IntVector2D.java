package semester1.practice12;

import java.util.Objects;

public final class IntVector2D {
    private final int dx;
    private final int dy;

    public IntVector2D(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    public int dotProduct(IntVector2D other) {
        return this.dx * other.dx + this.dy * other.dy;
    }

    public double norm() {
        return Math.hypot(dx, dy);
    }

    public boolean isZero() {
        return dx == 0 && dy == 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof IntVector2D other)) return false;
        return dx == other.dx && dy == other.dy;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dx, dy);
    }

    @Override
    public String toString() {
        return "<" + dx + ", " + dy + ">";
    }
}
