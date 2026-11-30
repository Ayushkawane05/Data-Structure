class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1)
            return nums[0];
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        int a = check(0, n - 1, nums, dp);
        Arrays.fill(dp, -1);

        return Math.max(a, check(1, n, nums, dp));

    }

    public int check(int i, int n, int[] nums, int[] dp) {
        // if (i == n - 1)
        //     return nums[i];
        if (i >= n)
            return 0;

        if (dp[i] != -1)
            return dp[i];

        int take = 0;
        if (i < n) {
            take = check(i + 2, n, nums, dp) + nums[i];
        }
        int not = check(i + 1, n, nums, dp);

        return dp[i] = Math.max(take, not);
    }
}