package semester1.practice10;

interface InvertibleOperator {
    Vec2D inverseTransform(Vec2D v);
}

class Rotation2DOperator extends AbstractVectorOperator implements InvertibleOperator {
    private final double alpha;

    public Rotation2DOperator(double alpha) {
        super("Rotation2D");
        this.alpha = alpha;
    }

    @Override
    public Vec2D transform(Vec2D v) {
        return new Vec2D(v.x * Math.cos(alpha) - v.y * Math.sin(alpha),
                v.x * Math.sin(alpha) + v.y * Math.cos(alpha));
    }

    @Override
    public Vec2D inverseTransform(Vec2D v) {
        return new Vec2D(v.x * Math.cos(-alpha) - v.y * Math.sin(-alpha),
                v.x * Math.sin(-alpha) + v.y * Math.cos(-alpha));
    }
}

class ProjectionXOperator extends AbstractVectorOperator {
    public ProjectionXOperator() { super("ProjectionX"); }

    @Override
    public Vec2D transform(Vec2D v) { return new Vec2D(v.x, 0.0); }
}
