package dev.amirreza.algorithms.dp;
/** 0/1 knapsack: each item can be selected at most once. */
public final class Knapsack01 {
    private Knapsack01() {}
    public static long topDown(int[] weights, long[] values, int capacity) {
        validate(weights, values, capacity);
        int n = weights.length;
        return solve(weights, values, n, capacity, new long[n + 1][capacity + 1], new boolean[n + 1][capacity + 1]);
    }
    private static long solve(int[] w, long[] v, int n, int cap, long[][] memo, boolean[][] seen) {
        if (n == 0 || cap == 0) return 0;
        if (seen[n][cap]) return memo[n][cap];
        long best = solve(w, v, n - 1, cap, memo, seen);
        int item = n - 1;
        if (w[item] <= cap)
            best = Math.max(best, Math.addExact(v[item], solve(w, v, n - 1, cap - w[item], memo, seen)));
        seen[n][cap] = true;
        return memo[n][cap] = best;
    }
    /** O(n * capacity) time and O(capacity) space. */
    public static long bottomUp(int[] weights, long[] values, int capacity) {
        validate(weights, values, capacity);
        long[] best = new long[capacity + 1];
        for (int i = 0; i < weights.length; i++)
            for (int cap = capacity; cap >= weights[i]; cap--)
                best[cap] = Math.max(best[cap], Math.addExact(values[i], best[cap - weights[i]]));
        return best[capacity];
    }
    private static void validate(int[] w, long[] v, int cap) {
        if (w == null || v == null || w.length != v.length)
            throw new IllegalArgumentException("weights and values must be non-null and have equal lengths");
        if (cap < 0) throw new IllegalArgumentException("capacity must not be negative");
        for (int i = 0; i < w.length; i++) {
            if (w[i] < 0 || v[i] < 0) throw new IllegalArgumentException("weights and values must not be negative");
        }
    }
}
