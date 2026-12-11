
class Solution {

    private final int N = -1000000;
    private int[][][] dp;

    public int cherryPickup(int[][] grid) {

        int n = grid.length;

        dp = new int[n][n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                Arrays.fill(dp[i][j], Integer.MIN_VALUE);
            }
        }

        int count = check(0, 0, 0, grid);

        return Math.max(0, count);
    }

    public int check(int r1, int c1, int r2, int[][] grid) {

        int c2 = r1 + c1 - r2;

        if (r1 >= grid.length || c1 >= grid[0].length ||
            r2 >= grid.length || c2 >= grid[0].length ||
            r1 < 0 || c1 < 0 || r2 < 0 || c2 < 0) {
            return N;
        }

        if (grid[r1][c1] == -1 || grid[r2][c2] == -1) {
            return N;
        }

        if (r1 == grid.length - 1 &&
            c1 == grid[0].length - 1) {
            return grid[r1][c1];
        }

        if (dp[r1][c1][r2] != Integer.MIN_VALUE) {
            return dp[r1][c1][r2];
        }

        int ch = grid[r1][c1];

        if (r1 != r2 || c1 != c2) {
            ch += grid[r2][c2];
        }

        int fr = check(r1 + 1, c1, r2 + 1, grid);
        int fd = check(r1 + 1, c1, r2, grid);
        int sr = check(r1, c1 + 1, r2 + 1, grid);
        int sd = check(r1, c1 + 1, r2, grid);

        int best = Math.max(
            Math.max(fr, fd),
            Math.max(sr, sd)
        );

        int result = ch + best;

        if (best <= N) {
            result = N;
        }

        return dp[r1][c1][r2] = result;
    }
}
