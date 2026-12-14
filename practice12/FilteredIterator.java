package semester1.practice12;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class FilteredIterator<T> implements Iterator<T>{
    private final Iterator<T> source;
    private final ElementFilter<T> filter;
    private T nextMatch;
    private boolean hasMatch;

    public FilteredIterator(Iterator<T> source, ElementFilter<T> filter) {
        this.source = source;
        this.filter = filter;
        advance();
    }

    private void advance() {
        hasMatch = false;
        nextMatch = null;
        while (source.hasNext()) {
            T candidate = source.next();
            if (filter.accept(candidate)) {
                nextMatch = candidate;
                hasMatch = true;
                break;
            }
        }
    }

    @Override
    public boolean hasNext() {
        return hasMatch;
    }

    @Override
    public T next() {
        if (!hasMatch) {
            throw new NoSuchElementException();
        }
        T current = nextMatch;
        advance();
        return current;
    }
}
