package semester1.practice08.homework;

public class Vector2D {
    private double x;
    private double y;

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Vector2D() {
        this(0.0, 0.0);
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getLength() {
        return Math.sqrt(x * x + y * y);
    }

    public double dotProduct(Vector2D other) {
        return this.x * other.x + this.y * other.y;
    }

    @Override
    public String toString() {
        return String.format("Vector2D(%.2f; %.2f) |L|=%.2f", x, y, getLength());
    }
}

class Vector3D extends Vector2D {
    private double z;

    public Vector3D(double x, double y, double z) {
        super(x, y);
        this.z = z;
    }

    public Vector3D() {
        super(0.0, 0.0);
        this.z = 0.0;
    }

    public double getZ() {
        return z;
    }

    public void setZ(double z) {
        this.z = z;
    }

    @Override
    public double getLength() {
        return Math.hypot(super.getLength(), z);
    }

    public double dotProduct(Vector3D other) {
        return super.dotProduct(other) + this.z * other.z;
    }

    public Vector3D crossProduct(Vector3D other) {
        double cx = this.getY() * other.z - this.z * other.getY();
        double cy = this.z * other.getX() - this.getX() * other.z;
        double cz = this.getX() * other.getY() - this.getY() * other.getX();
        return new Vector3D(cx, cy, cz);
    }

    @Override
    public String toString() {
        return String.format("Vector3D(%.2f; %.2f; %.2f) |L|=%.2f", getX(), getY(), z, getLength());
    }
}

class ForceVector3D extends Vector3D {
    private String forceName;

    public ForceVector3D(String forceName, double fx, double fy, double fz) {
        super(fx, fy, fz);
        this.forceName = forceName;
    }

    public String getForceName() {
        return forceName;
    }

    public double calculateWork(Vector3D displacement) {
        return this.dotProduct(displacement);
    }

    public double calculateAcceleration(double massKg) {
        if (massKg <= 0) {
            return 0.0;
        }
        return this.getLength() / massKg;
    }

    @Override
    public String toString() {
        return String.format("Force[name='%s', %s |F|=%.2f Н]", forceName, super.toString(), getLength());
    }
}
