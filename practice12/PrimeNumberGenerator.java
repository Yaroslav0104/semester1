package semester1.practice12;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class PrimeNumberGenerator implements Iterable<Integer>{
    private final int maxLimit;

    public PrimeNumberGenerator(int maxLimit) {
        this.maxLimit = maxLimit;
    }

    private static boolean isPrime(int n) {
        if (n < 2) return false;
        int limit = (int) Math.sqrt(n);
        for (int i = 2; i <= limit; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<>() {
            private int candidate = 2;
            private Integer nextPrime = findNext();

            private Integer findNext() {
                while (candidate <= maxLimit) {
                    int current = candidate++;
                    if (isPrime(current)) {
                        return current;
                    }
                }
                return null;
            }

            @Override
            public boolean hasNext() {
                return nextPrime != null;
            }

            @Override
            public Integer next() {
                if (nextPrime == null) {
                    throw new NoSuchElementException();
                }
                int result = nextPrime;
                nextPrime = findNext();
                return result;
            }
        };
    }
}
