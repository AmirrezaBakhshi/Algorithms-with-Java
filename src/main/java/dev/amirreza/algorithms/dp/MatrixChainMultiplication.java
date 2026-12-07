package dev.amirreza.algorithms.dp;
/** Minimum scalar multiplication cost for a chain of compatible matrices. */
public final class MatrixChainMultiplication {
    private MatrixChainMultiplication() {}
    /** dimensions[i - 1] x dimensions[i] is the shape of matrix i. */
    public static long topDown(long[] dimensions) {
        validate(dimensions);
        int n = dimensions.length - 1;
        return solve(dimensions, 0, n - 1, new long[n][n], new boolean[n][n]);
    }
    private static long solve(long[] d, int i, int j, long[][] memo, boolean[][] seen) {
        if (i == j) return 0;
        if (seen[i][j]) return memo[i][j];
        long best = Long.MAX_VALUE;
        for (int k = i; k < j; k++) {
            long sub = Math.addExact(solve(d, i, k, memo, seen), solve(d, k + 1, j, memo, seen));
            long product = Math.multiplyExact(Math.multiplyExact(d[i], d[k + 1]), d[j + 1]);
            best = Math.min(best, Math.addExact(sub, product));
        }
        seen[i][j] = true;
        return memo[i][j] = best;
    }
    /** O(n^3) time and O(n^2) space. */
    public static long bottomUp(long[] d) {
        validate(d);
        int n = d.length - 1;
        long[][] cost = new long[n][n];
        for (int length = 2; length <= n; length++) {
            for (int i = 0; i <= n - length; i++) {
                int j = i + length - 1;
                cost[i][j] = Long.MAX_VALUE;
                for (int k = i; k < j; k++) {
                    long product = Math.multiplyExact(Math.multiplyExact(d[i], d[k + 1]), d[j + 1]);
                    long candidate = Math.addExact(Math.addExact(cost[i][k], cost[k + 1][j]), product);
                    cost[i][j] = Math.min(cost[i][j], candidate);
                }
            }
        }
        return cost[0][n - 1];
    }
    private static void validate(long[] d) {
        if (d == null || d.length < 2) throw new IllegalArgumentException("At least two dimensions are required");
        for (long value : d) if (value <= 0) throw new IllegalArgumentException("Dimensions must be positive");
    }
}
