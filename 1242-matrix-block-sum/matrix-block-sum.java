class Solution {
    public int[][] matrixBlockSum(int[][] nums, int k) {
        int n = nums.length, m = nums[0].length;
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[0].length; j++) {
                int top = 0;
                int left = 0;
                int d = 0;
                if (i - 1 >= 0)
                    top = nums[i - 1][j];
                if (j - 1 >= 0)
                    left = nums[i][j - 1];
                if (i - 1 >= 0 && j - 1 >= 0)
                    d = nums[i - 1][j - 1];

                nums[i][j] += top + left - d;
            }
        }
        int[][] ans = new int[n][m];

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[0].length; j++) {
                int li = Math.min(n - 1, i + k);
                int lj = Math.min(m - 1, j + k);

                int si = Math.max(i - k, 0);
                int sj = Math.max(j - k, 0);

                int top = 0;
                int left = 0;
                int d = 0;

                if (si - 1 >= 0)
                    top = nums[si - 1][lj];
                if (sj - 1 >= 0)
                    left = nums[li][sj - 1];
                if (si - 1 >= 0 && sj - 1 >= 0)
                    d = nums[si - 1][sj - 1];
                System.out.println(top);
                ans[i][j] = nums[li][lj] - top - left + d;

            }
        }
        return ans;

    }
}