class Solution {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> {
                    if (a[0] != b[0]) {
                        return Integer.compare(a[0], b[0]);
                    }
                    return Integer.compare(b[1], a[1]);
                });

        for (int i = 0; i < nums.size(); i++) {
            for (int j = 0; j < nums.get(i).size(); j++) {
                int b = i + j;
                pq.add(new int[] { b, i, j });
            }
        }

        int[] arr = new int[pq.size()];
        int i = 0;
        while (!pq.isEmpty()) {
            int[] num = pq.poll();

            arr[i++] = nums.get(num[1]).get(num[2]);
        }

        return arr;
    }
}