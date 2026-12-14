package semester1.practice09;

abstract class AbstractCompressor {
    private final String algorithmName;

    public AbstractCompressor(String algorithmName) { this.algorithmName = algorithmName; }

    public abstract int estimateCompressedSize(int originalSizeBytes);

    public double getCompressionRatio(int originalSizeBytes) {
        if (originalSizeBytes <= 0) return 0.0;
        int compressed = estimateCompressedSize(originalSizeBytes);
        return (1.0 - (double) compressed / originalSizeBytes) * 100.0;
    }

    @Override
    public String toString() { return "Compressor[" + algorithmName + "]"; }
}
class ZipCompressor extends AbstractCompressor {
    public ZipCompressor() { super("DEFLATE-ZIP"); }

    @Override
    public int estimateCompressedSize(int originalSizeBytes) {
        return (int) (originalSizeBytes * 0.55);
    }
}

class UltraLzmaCompressor extends AbstractCompressor {
    public UltraLzmaCompressor() { super("LZMA2-ULTRA"); }

    @Override
    public int estimateCompressedSize(int originalSizeBytes) {
        return (int) (originalSizeBytes * 0.30) + 128;
    }
}
