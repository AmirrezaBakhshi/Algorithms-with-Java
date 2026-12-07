package dev.amirreza.algorithms.dp;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class RodCuttingTest {
    private final long[] prices = {1, 5, 8, 9, 10, 17, 17, 20};
    @Test void bothApproachesFindOptimalRevenue() {
        assertEquals(22, RodCutting.topDown(prices, 8));
        assertEquals(22, RodCutting.bottomUp(prices, 8));
    }
    @Test void zeroLengthRodHasZeroRevenue() {
        assertEquals(0, RodCutting.topDown(prices, 0));
        assertEquals(0, RodCutting.bottomUp(prices, 0));
    }
    @Test void rejectsMissingPriceEntries() {
        assertThrows(IllegalArgumentException.class, () -> RodCutting.bottomUp(prices, 9));
    }
}
