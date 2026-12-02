class Solution {
    List<List<Integer>> list = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> li = new ArrayList<>();
        check(nums, li, 0);
        return list;
    }

    public void check(int[] nums, List<Integer> li, int i) {
        if (i == nums.length) {
            list.add(new ArrayList<>(li));
            return;
        }

        check(nums, li, i + 1);
        li.add(nums[i]);
        check(nums, li, i + 1);
        li.remove(li.size() - 1);

    }
}