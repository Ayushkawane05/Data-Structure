
class Solution {

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] sum = new long[n + 1];
        long[] costsum = new long[n + 1];

        for (int i = 0; i < n; i++) {
            sum[i + 1] = sum[i] + nums[i];
            costsum[i + 1] = costsum[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {

            for (int j = 0; j < i; j++) {

                long segmentCost = costsum[i] - costsum[j];

                long current =
                    dp[j]
                    + sum[i] * segmentCost
                    + (long) k * (costsum[n] - costsum[j]);

                dp[i] = Math.min(dp[i], current);
            }
        }

        return dp[n];
    }
}
