class Solution {
    public double extremumRatioSum(int[] nums) {
        double ans = 0.000;
        for (int i = 0; i < nums.length; i++) {
            double max = (double) nums[i];
            double min = (double) nums[i];
            for (int j = i; j < nums.length; j++) {
                double num = (double) nums[j];
                max = Math.max(max, num);
                min = Math.min(min, num);

                ans += max / min;

            }
        }
        return ans;
    }
}