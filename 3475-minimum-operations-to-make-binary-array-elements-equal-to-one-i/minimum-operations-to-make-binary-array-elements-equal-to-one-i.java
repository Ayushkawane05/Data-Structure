class Solution {
    public int minOperations(int[] nums) {
        int j = 1, k = 2, n = nums.length;
        int swap = 0;
        for (int i = 0; k < n && i < n - 2; i++) {
            if (nums[i] == 1)
                continue;
            j = i + 1;
            k = j + 1;

            nums[i] = Math.abs(nums[i] - 1);
            nums[j] = Math.abs(nums[j] - 1);
            nums[k] = Math.abs(nums[k] - 1);
            swap++;
        }

        if (nums[n - 1] == 1 && nums[n - 2] == 1 && nums[n - 3] == 1)
            return swap;
        return -1;

    }
}