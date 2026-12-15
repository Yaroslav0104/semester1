package semester1.practice13.homework;

import java.util.Objects;

public abstract class Shape {
    private final String id;
    private final String color;

    protected Shape(String id, String color) {
        this.id = id;
        this.color = color;
    }

    public String getId() {
        return id;
    }

    public String getColor() {
        return color;
    }

    public abstract String getType();

    public abstract double getArea();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Shape other)) return false;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return getType() + " [" + color + ", площа = " + String.format("%.2f", getArea()) + "]";
    }
}
