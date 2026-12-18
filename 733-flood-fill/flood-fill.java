class Solution {
    public int[][] floodFill(int[][] nums, int sr, int sc, int color) {
        int c = nums[sr][sc];
        if (c == color)
            return nums;

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[] { sr, sc });
        nums[sr][sc] = color;

        int arr[][] = new int[][] { { 1, 0 }, { 0, 1 }, { -1, 0 }, { 0, -1 } };

        while (!q.isEmpty()) {
            int[] ar = q.poll();
            int a = ar[0];
            int b = ar[1];


            for (int k = 0; k < 4; k++) {
                int u = a + arr[k][0];
                int v = b + arr[k][1];

                if (u < 0 || v < 0 || u == nums.length || v == nums[0].length || nums[u][v] != c) {
                    continue;
                }
                if (nums[u][v] == color)
                    continue;

                nums[u][v] = color;

                q.offer(new int[] { u, v });
            }
        }
        return nums;

    }
}