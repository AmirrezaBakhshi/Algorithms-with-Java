package dev.amirreza.algorithms.amortized;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class BinaryCounterTest {
    @Test void incrementsWithoutOverflow() {
        int[] bits = {0, 1, 1, 1};
        assertFalse(BinaryCounter.increment(bits));
        assertArrayEquals(new int[]{1, 0, 0, 0}, bits);
    }
    @Test void reportsOverflowAndWrapsToZero() {
        int[] bits = {1, 1, 1};
        assertTrue(BinaryCounter.increment(bits));
        assertArrayEquals(new int[]{0, 0, 0}, bits);
    }
    @Test void rejectsNonBinaryInput() {
        assertThrows(IllegalArgumentException.class, () -> BinaryCounter.increment(new int[]{0, 2, 1}));
    }
}
