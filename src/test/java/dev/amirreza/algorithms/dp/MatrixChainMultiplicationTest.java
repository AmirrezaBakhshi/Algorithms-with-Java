package dev.amirreza.algorithms.dp;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class MatrixChainMultiplicationTest {
    @Test void bothApproachesFindTheClrsOptimalCost() {
        long[] d = {30, 35, 15, 5, 10, 20, 25};
        assertEquals(15125, MatrixChainMultiplication.topDown(d));
        assertEquals(15125, MatrixChainMultiplication.bottomUp(d));
    }
    @Test void oneMatrixRequiresNoMultiplications() {
        assertEquals(0, MatrixChainMultiplication.bottomUp(new long[]{4, 7}));
    }
    @Test void rejectsNonPositiveDimensions() {
        assertThrows(IllegalArgumentException.class, () -> MatrixChainMultiplication.topDown(new long[]{10, 0, 5}));
    }
}
