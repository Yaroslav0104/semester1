package semester1.practice12;

public abstract class AbstractShape {
    private final String name;

    protected AbstractShape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double area();

    @Override
    public String toString() {
        return name + " [area=" + String.format("%.2f", area()) + "]";
    }
}
