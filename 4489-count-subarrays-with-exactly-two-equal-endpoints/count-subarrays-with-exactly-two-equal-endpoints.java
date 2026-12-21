class Solution {
    public int countSubarrays(int[] nums) {
        int j = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

        }
        int ans = 0;
        for (int num : map.values()) {

            ans += num - 1;
        }
        return ans;
    }
}