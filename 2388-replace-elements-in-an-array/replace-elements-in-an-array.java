class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int num[] : op) {
            int i = map.get(num[0]);

            map.remove(nums[i]);
            nums[i] = num[1];
            map.put(nums[i], i);
        }
        return nums;
    }
}