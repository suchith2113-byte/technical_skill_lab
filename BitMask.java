public class ResourceAllocation {
    public int minCost(int[][] cost) {
        int n = cost.length;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, Integer.MAX_VALUE / 2);
        dp[0] = 0;

        for (int mask = 0; mask < (1 << n); mask++) {
            int taskIdx = Integer.bitCount(mask);
            if (taskIdx < n) {
                for (int worker = 0; worker < n; worker++) {
                    if ((mask & (1 << worker)) == 0) {
                        int nextMask = mask | (1 << worker);
                        dp[nextMask] = Math.min(dp[nextMask], dp[mask] + cost[taskIdx][worker]);
                    }
                }
            }
        }
        return dp[(1 << n) - 1];
    }
}