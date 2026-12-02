class Solution {

    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> li = new ArrayList<>();
        check(n, k, li, 0, list);
        return list;
    }

    public void check(int n, int k, List<Integer> li, int idx, List<List<Integer>> list) {
        if (k == 0) {
            list.add(new ArrayList<>(li));
        }
        for (int i = idx + 1; i <= n; i++) {
            li.add(i);
            check(n, k - 1, li, i, list);
            li.remove(li.size() - 1);
        }
    }
}