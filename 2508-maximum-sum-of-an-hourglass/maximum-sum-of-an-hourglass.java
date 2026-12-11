class Solution {
    public int maxSum(int[][] nums) {
        int ans = 0, n = nums.length, m = nums[0].length;
        for (int i = 0; i < n - 2; i++) {
            for (int j = 0; j < m - 2; j++) {
                int sum = 0;
                for (int k = 0; k < 3; k++) {
                    sum += nums[i][j + k];
                    sum += nums[i + 2][j + k];
                }

                sum += nums[i + 1][j + 1];

                ans = Math.max(ans, sum);
            }
        }
        return ans;
    }
}