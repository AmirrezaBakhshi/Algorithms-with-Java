package dev.amirreza.algorithms.dp;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class Knapsack01Test {
    @Test void bothApproachesFindOptimalSelection() {
        int[] w = {2, 3, 4, 5}; long[] v = {3, 4, 5, 6};
        assertEquals(7, Knapsack01.topDown(w, v, 5));
        assertEquals(7, Knapsack01.bottomUp(w, v, 5));
    }
    @Test void zeroWeightItemIsSelectedAtMostOnce() {
        assertEquals(10, Knapsack01.bottomUp(new int[]{0, 2}, new long[]{5, 5}, 2));
        assertEquals(10, Knapsack01.topDown(new int[]{0, 2}, new long[]{5, 5}, 2));
    }
    @Test void zeroCapacityCanStillSelectZeroWeightItems() {
        assertEquals(5, Knapsack01.topDown(new int[]{0}, new long[]{5}, 0));
        assertEquals(5, Knapsack01.bottomUp(new int[]{0}, new long[]{5}, 0));
    }
    @Test void rejectsMismatchedInputs() {
        assertThrows(IllegalArgumentException.class, () -> Knapsack01.topDown(new int[]{1}, new long[]{1, 2}, 1));
    }
}
