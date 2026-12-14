package semester1.practice10;

abstract class AbstractVectorOperator {
    private final String name;
    public AbstractVectorOperator(String name) { this.name = name; }
    public abstract Vec2D transform(Vec2D v);
}
