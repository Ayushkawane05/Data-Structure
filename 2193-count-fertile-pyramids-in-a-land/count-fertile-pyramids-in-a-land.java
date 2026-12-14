class Solution {
    public int countPyramids(int[][] nums) {
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[0].length; j++) {
                ans += check(nums, i, j);
            }
        }
        return ans;

    }

    public int check(int[][] nums, int i, int j) {
        int ans = upyramid(nums, i, j);
        if (ans == -1)
            ans = 0;
        int aws = dpyramid(nums, i, j);
        if (aws == -1)
            aws = 0;

        return ans + aws;
    }

    public int upyramid(int[][] nums, int i, int j) {
        int n = nums.length;
        int m = nums[0].length;
        int s = j, e = j;
        int u = i;

        int py = -1;
        boolean up = true;
        while (s >= 0 && e < m && u >= 0) {
            for (int x = s; x <= e; x++) {
                if (nums[u][x] == 0) {
                    return py;
                }
            }
            py++;
            s--;
            e++;
            u--;
        }
        return py;
    }

    public int dpyramid(int[][] nums, int i, int j) {
        int n = nums.length;
        int m = nums[0].length;
        int s = j, e = j;
        int d = i;

        int py = -1;
        boolean up = true;
        while (s >= 0 && e < m && d < n) {
            for (int x = s; x <= e; x++) {
                if (nums[d][x] == 0) {
                    return py;
                }
            }
            py++;
            s--;
            e++;
            d++;
        }
        return py;
    }
}