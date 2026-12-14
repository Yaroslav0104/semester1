package semester1.practice08.homework;
import java.util.Arrays;

public class Circle {
    private double radius;

    public Circle(double radius) {
        setRadius(radius);
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius <= 0) {
            System.out.println("[Попередження] Радіус має бути > 0. Встановлено значення за замовчуванням: 1.0");
            this.radius = 1.0;
        } else {
            this.radius = radius;
        }
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getCircumference() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return String.format("Circle[r=%.2f, S=%.2f, C=%.2f]", radius, getArea(), getCircumference());
    }
}

class Cylinder extends Circle {
    private double height;

    public Cylinder(double radius, double height) {
        super(radius);
        setHeight(height);
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if (height <= 0) {
            System.out.println("[Попередження] Висота циліндра має бути > 0. Встановлено значення за замовчуванням: 1.0");
            this.height = 1.0;
        } else {
            this.height = height;
        }
    }

    public double getVolume() {
        return super.getArea() * height;
    }

    public double getTotalSurfaceArea() {
        return 2 * super.getArea() + super.getCircumference() * height;
    }

    @Override
    public String toString() {
        return String.format("Cylinder[base=%s, h=%.2f, V=%.2f, TotalArea=%.2f]",
                super.toString(), height, getVolume(), getTotalSurfaceArea());
    }
}

class Cone extends Circle {
    private double height;

    public Cone(double radius, double height) {
        super(radius);
        setHeight(height);
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if (height <= 0) {
            System.out.println("[Попередження] Висота конуса має бути > 0. Встановлено значення за замовчуванням: 1.0");
            this.height = 1.0;
        } else {
            this.height = height;
        }
    }

    public double getSlantHeight() {
        double r = getRadius();
        return Math.sqrt(r * r + height * height);
    }

    public double getVolume() {
        return (super.getArea() * height) / 3.0;
    }

    public double getTotalSurfaceArea() {
        return super.getArea() + Math.PI * getRadius() * getSlantHeight();
    }

    @Override
    public String toString() {
        return String.format("Cone[base=%s, h=%.2f, l=%.2f, V=%.2f, TotalArea=%.2f]",
                super.toString(), height, getSlantHeight(), getVolume(), getTotalSurfaceArea());
    }
}
