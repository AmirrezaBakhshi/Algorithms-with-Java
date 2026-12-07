package dev.amirreza.algorithms.dp;
import java.util.Arrays;
/** Top-down and bottom-up solutions to the rod-cutting problem. */
public final class RodCutting {
    private RodCutting() {}
    /** prices[i - 1] is the price of a piece of length i. */
    public static long topDown(long[] prices, int length) {
        validate(prices, length);
        long[] memo = new long[length + 1];
        Arrays.fill(memo, Long.MIN_VALUE);
        memo[0] = 0;
        return solve(prices, length, memo);
    }
    private static long solve(long[] prices, int length, long[] memo) {
        if (memo[length] != Long.MIN_VALUE) return memo[length];
        long best = Long.MIN_VALUE;
        for (int cut = 1; cut <= length; cut++)
            best = Math.max(best, prices[cut - 1] + solve(prices, length - cut, memo));
        return memo[length] = best;
    }
    /** O(n^2) time and O(n) auxiliary space. */
    public static long bottomUp(long[] prices, int length) {
        validate(prices, length);
        long[] revenue = new long[length + 1];
        for (int rod = 1; rod <= length; rod++) {
            long best = Long.MIN_VALUE;
            for (int cut = 1; cut <= rod; cut++)
                best = Math.max(best, prices[cut - 1] + revenue[rod - cut]);
            revenue[rod] = best;
        }
        return revenue[length];
    }
    private static void validate(long[] prices, int length) {
        if (prices == null) throw new IllegalArgumentException("prices must not be null");
        if (length < 0 || length > prices.length)
            throw new IllegalArgumentException("length must be between 0 and prices.length");
    }
}
