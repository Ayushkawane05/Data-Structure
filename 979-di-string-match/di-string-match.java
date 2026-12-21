class Solution {
    public int[] diStringMatch(String s) {
        int n = s.length();
        int i = 0, k = 0;
        int[] ans = new int[n + 1];
        for (char num : s.toCharArray()) {
            if (num == 'I') {
                ans[k] = i;
                i++;
            } else {
                ans[k] = n;
                n--;
            }
            k++;
        }
        ans[k] = i;
        return ans;

    }
}