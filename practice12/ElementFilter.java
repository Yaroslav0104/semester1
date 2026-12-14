package semester1.practice12;

@FunctionalInterface
public interface ElementFilter<T> {
    boolean accept(T element);
}
