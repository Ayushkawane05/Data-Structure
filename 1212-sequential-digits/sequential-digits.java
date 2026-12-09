class Solution {
    public List<Integer> sequentialDigits(int low, int high) {
        String s = "123456789";
        Set<Integer> set = new HashSet<>();
        for (int i = 1; i < 10; i++) {
            int num = i;
            int j = (i % 10) + 1;
            while (num < high && j < 10) {
                num = num * 10 + j;
                j++;
                if (num >= low && num <= high)
                    set.add(num);
            }
        }
        List<Integer> li = new ArrayList<>();

        for (int num : set)
            li.add(num);

        Collections.sort(li);
        return li;
    }
}