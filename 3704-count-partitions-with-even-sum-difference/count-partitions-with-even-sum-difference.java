class Solution {
    public int countPartitions(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] += nums[i - 1];
        }
        return nums[nums.length - 1] % 2 == 0 ? nums.length - 1 : 0;
    }
}