class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        int n = nums.length;
        for (int num : nums) {
            sum += num;
        }
        int val = Integer.MAX_VALUE, index = 0;
        long prefix = 0, minDiff = Long.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {
            prefix = prefix + nums[i];
            sum = sum - nums[i];

            long a = prefix / (i + 1);
            long b = (i == n - 1) ? 0 : sum / (n - i - 1);
            long diff = Math.abs(a - b);

            if (diff < minDiff) {
                minDiff = diff;
                index = i;
            }
        }
        return index;
    }
}