package semester1.practice10.homework;

interface Scalable2D {
    double MIN_SCALE_FACTOR = 0.1;

    void scale(double factor);
}
interface Rotatable2D {
    void rotate(double deltaDegrees);

    double getRotationAngle();
}

abstract class AbstractShape2D {
    private final String name;
    private double centerX;
    private double centerY;

    public AbstractShape2D(String name, double centerX, double centerY) {
        this.name = (name == null || name.isBlank()) ? "Shape" : name;
        this.centerX = centerX;
        this.centerY = centerY;
    }

    public String getName() {
        return name;
    }

    public double getCenterX() {
        return centerX;
    }

    public double getCenterY() {
        return centerY;
    }

    public void setCenter(double centerX, double centerY) {
        this.centerX = centerX;
        this.centerY = centerY;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    public final double getIsoperimetricQuotient() {
        double p = getPerimeter();
        if (p == 0.0) return 0.0;
        return (4.0 * Math.PI * getArea()) / (p * p);
    }

    @Override
    public String toString() {
        return String.format("%s['%s', center=(%.1f; %.1f) | S=%.2f, P=%.2f, Q=%.4f]",
                getClass().getSimpleName(), name, centerX, centerY, getArea(), getPerimeter(), getIsoperimetricQuotient());
    }
}

class CircleShape extends AbstractShape2D implements Scalable2D {
    private double radius;

    public CircleShape(String name, double centerX, double centerY, double radius) {
        super(name, centerX, centerY);
        this.radius = Math.max(MIN_SCALE_FACTOR, radius);
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public void scale(double factor) {
        double effectiveFactor = Math.max(MIN_SCALE_FACTOR, factor);
        this.radius = Math.max(MIN_SCALE_FACTOR, this.radius * effectiveFactor);
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2.0 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return String.format("CircleShape['%s', center=(%.1f; %.1f), r=%.2f | S=%.2f, P=%.2f, Q=%.4f]",
                getName(), getCenterX(), getCenterY(), radius, getArea(), getPerimeter(), getIsoperimetricQuotient());
    }
}

class RectangleShape extends AbstractShape2D implements Scalable2D, Rotatable2D {
    private double width;
    private double height;
    private double rotationAngle;

    public RectangleShape(String name, double centerX, double centerY, double width, double height) {
        super(name, centerX, centerY);
        this.width = Math.max(MIN_SCALE_FACTOR, width);
        this.height = Math.max(MIN_SCALE_FACTOR, height);
        this.rotationAngle = 0.0;
    }

    @Override
    public void scale(double factor) {
        double effectiveFactor = Math.max(MIN_SCALE_FACTOR, factor);
        this.width = Math.max(MIN_SCALE_FACTOR, this.width * effectiveFactor);
        this.height = Math.max(MIN_SCALE_FACTOR, this.height * effectiveFactor);
    }

    @Override
    public void rotate(double deltaDegrees) {
        this.rotationAngle = ((this.rotationAngle + deltaDegrees) % 360.0 + 360.0) % 360.0;
    }

    @Override
    public double getRotationAngle() {
        return rotationAngle;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2.0 * (width + height);
    }

    @Override
    public String toString() {
        return String.format("RectangleShape['%s', center=(%.1f; %.1f), %.2fx%.2f, angle=%.1f° | S=%.2f, P=%.2f, Q=%.4f]",
                getName(), getCenterX(), getCenterY(), width, height, rotationAngle,
                getArea(), getPerimeter(), getIsoperimetricQuotient());
    }
}

final class ImmutableReferenceSquare extends AbstractShape2D {
    private final double side;

    public ImmutableReferenceSquare(String name, double centerX, double centerY, double side) {
        super(name, centerX, centerY);
        this.side = Math.max(0.1, side);
    }

    @Override
    public double getArea() {
        return side * side;
    }

    @Override
    public double getPerimeter() {
        return 4.0 * side;
    }

    @Override
    public String toString() {
        return String.format("ImmutableReferenceSquare['%s', center=(%.1f; %.1f), side=%.2f | S=%.2f, P=%.2f, Q=%.4f]",
                getName(), getCenterX(), getCenterY(), side, getArea(), getPerimeter(), getIsoperimetricQuotient());
    }
}
