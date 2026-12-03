class Solution {
    List<List<Integer>> list = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        Arrays.sort(nums);
        List<Integer> li = new ArrayList<>();
        check(nums, target, 0, li);
        return list;
    }

    public void check(int[] nums, int target, int i, List<Integer> li) {
        if (target == 0) {
            list.add(new ArrayList<>(li));
            return;
        }
        if (target < 0)
            return;

        for (int j = i; j < nums.length; j++) {
            if (j > i && nums[j] == nums[j - 1])
                continue;
            if (nums[i] > target)
                break;
            li.add(nums[j]);
            check(nums, target - nums[j], j + 1, li);
            li.remove(li.size() - 1);
        }
    }
}