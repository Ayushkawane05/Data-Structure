class Solution {
    long dp[][][];

    public long maxScore(int[][] nums, int[][] t, int[] d) {
        int n = nums.length;

        dp = new long[n][3][n + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 3; j++) {
                Arrays.fill(dp[i][j], Long.MIN_VALUE);
            }
        }

        long ans = Long.MIN_VALUE;
        for (int i = 0; i < 3; i++) {
            ans = Math.max(ans, nums[0][i] + check(nums, t, d, 1, i, 1));
        }
        return ans;
    }

    public long check(int[][] e, int[][] t, int[] d, int i, int j, int k) {
        if (i >= e.length)
            return 0;

        if (dp[i][j][k] != Long.MIN_VALUE)
            return dp[i][j][k];

        long ans = Long.MIN_VALUE;
        for (int x = 0; x < 3; x++) {
            if (x == j) {
                long b = check(e, t, d, i + 1, x, k + 1) - (long) d[x] * k + e[i][x];
                ans = Math.max(ans, b);
            } else {
                long a = check(e, t, d, i + 1, x, 1) - t[j][x] + e[i][x];

                ans = Math.max(ans, a);
            }
        }
        return dp[i][j][k] = ans;
    }
}