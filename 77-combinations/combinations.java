class Solution {
    List<List<Integer>> list = new ArrayList<>();

    public List<List<Integer>> combine(int n, int k) {
        List<Integer> li = new ArrayList<>();
        check(n, k, li, 0);
        return list;
    }

    public void check(int n, int k, List<Integer> li, int idx) {
        if (k == 0) {
            list.add(new ArrayList<>(li));
        }
        for (int i = idx + 1; i <= n; i++) {
            li.add(i);
            check(n, k - 1, li, i);
            li.remove(li.size() - 1);
        }
    }
}