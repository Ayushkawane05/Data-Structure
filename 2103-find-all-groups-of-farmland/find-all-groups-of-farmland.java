
class Solution {
    public int[][] findFarmland(int[][] nums) {

        List<int[]> ans = new ArrayList<>();

        int n = nums.length;
        int m = nums[0].length;

        Queue<int[]> q = new LinkedList<>();

        int[][] dir = {
            {1, 0}, {0, 1}, {-1, 0}, {0, -1}
        };

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (nums[i][j] == 0)
                    continue;

                q.offer(new int[]{i, j});
                nums[i][j] = 0;

                int si = n;
                int sj = m;
                int ei = 0;
                int ej = 0;

                while (!q.isEmpty()) {

                    int[] arr = q.poll();

                    int a = arr[0];
                    int b = arr[1];

                    si = Math.min(si, a);
                    sj = Math.min(sj, b);

                    ei = Math.max(ei, a);
                    ej = Math.max(ej, b);

                    for (int k = 0; k < 4; k++) {

                        int u = a + dir[k][0];
                        int v = b + dir[k][1];

                        if (u < 0 || u >= n ||
                            v < 0 || v >= m ||
                            nums[u][v] == 0) {
                            continue;
                        }

                        q.offer(new int[]{u, v});

                        nums[u][v] = 0;
                    }
                }

                ans.add(new int[]{si, sj, ei, ej});
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
