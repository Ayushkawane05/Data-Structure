class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        Integer[] arr = new Integer[nums.length+1];
        List<Integer> li = new ArrayList<>();
        for (int num : nums) {
            if (arr[num] != null)
                li.add(num);
            else
                arr[num] = 1;
        }
        return li;

    }
}