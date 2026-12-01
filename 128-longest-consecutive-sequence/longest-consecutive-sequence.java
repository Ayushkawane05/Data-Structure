class Solution {
    public int longestConsecutive(int[] nums) {
        int ans = 0;
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }


        for (int num : set) {
            int a = num;
            int count = 0;
            if (!set.contains(num + 1)) {
                while (set.contains(a)) {
                    count++;
                    a--;
                }
            }
            ans = Math.max(ans, count);
        }

        return ans;
    }
}