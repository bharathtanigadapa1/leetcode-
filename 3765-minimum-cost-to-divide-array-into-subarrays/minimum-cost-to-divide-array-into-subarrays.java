class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];
        int[] deque = new int[n + 1];
        int head = 0, tail = 0;

        // j = 0 is the initial split point
        deque[tail++] = 0;

        for (int r = 1; r <= n; r++) {
            long slope = prefNums[r] + k;

            // Pop front while next line is better or equal at current query slope
            while (tail - head >= 2 &&
                   eval(dp, prefCost, deque[head + 1], slope) <= eval(dp, prefCost, deque[head], slope)) {
                head++;
            }

            int bestJ = deque[head];
            dp[r] = dp[bestJ]
                    + prefNums[r] * (prefCost[r] - prefCost[bestJ])
                    + k * (totalCost - prefCost[bestJ]);

            // Maintain lower convex hull using cross-multiplication to avoid precision loss
            while (tail - head >= 2 && isBad(dp, prefCost, deque[tail - 2], deque[tail - 1], r)) {
                tail--;
            }
            deque[tail++] = r;
        }

        return dp[n];
    }

    private long eval(long[] dp, long[] prefCost, int j, long slope) {
        return dp[j] - slope * prefCost[j];
    }

    // Returns true if line b is dominated by lines a and c on the lower hull
    private boolean isBad(long[] dp, long[] prefCost, int a, int b, int c) {
        long xA = prefCost[a], yA = dp[a];
        long xB = prefCost[b], yB = dp[b];
        long xC = prefCost[c], yC = dp[c];

        // (yB - yA) / (xB - xA) >= (yC - yB) / (xC - xB)
        // Use BigInteger or double/128-bit check if products can exceed signed 64-bit long
        java.math.BigInteger lhs = java.math.BigInteger.valueOf(yB - yA)
                .multiply(java.math.BigInteger.valueOf(xC - xB));
        java.math.BigInteger rhs = java.math.BigInteger.valueOf(yC - yB)
                .multiply(java.math.BigInteger.valueOf(xB - xA));
        return lhs.compareTo(rhs) >= 0;
    }
}