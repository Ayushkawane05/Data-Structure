
class Solution {

    public int countPyramids(int[][] nums) {

        int n = nums.length;
        int m = nums[0].length;

        int[][] dp1 = new int[n][m];
        int[][] dp2 = new int[n][m];

        for (int i = 0; i < n; i++) {
            dp1[i] = nums[i].clone();
            dp2[i] = nums[i].clone();
        }

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m - 1; j++) {

                if (nums[i][j] == 0)
                    continue;

                dp1[i][j] = 1 + Math.min(
                    dp1[i - 1][j - 1],
                    Math.min(dp1[i - 1][j], dp1[i - 1][j + 1])
                );
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            for (int j = 1; j < m - 1; j++) {

                if (nums[i][j] == 0)
                    continue;

                dp2[i][j] = 1 + Math.min(
                    dp2[i + 1][j - 1],
                    Math.min(dp2[i + 1][j], dp2[i + 1][j + 1])
                );
            }
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (nums[i][j] == 0)
                    continue;

                ans += dp1[i][j] - 1;
                ans += dp2[i][j] - 1;
            }
        }

        return ans;
    }
}
