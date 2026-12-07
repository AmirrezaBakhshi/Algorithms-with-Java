package dev.amirreza.algorithms.amortized;
/** In-place increment of a fixed-width binary counter (most significant bit first). */
public final class BinaryCounter {
    private BinaryCounter() {}
    /** Returns true when incrementing an all-ones counter wraps it to zero. */
    public static boolean increment(int[] bits) {
        if (bits == null) throw new IllegalArgumentException("bits must not be null");
        for (int bit : bits) if (bit != 0 && bit != 1)
            throw new IllegalArgumentException("bits must contain only 0 or 1");
        for (int i = bits.length - 1; i >= 0; i--) {
            if (bits[i] == 0) { bits[i] = 1; return false; }
            bits[i] = 0;
        }
        return bits.length > 0;
    }
}
