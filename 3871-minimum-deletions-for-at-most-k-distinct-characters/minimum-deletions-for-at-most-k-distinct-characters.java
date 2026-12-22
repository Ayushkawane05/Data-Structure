class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] arr = new int[26];

        for (char ch : s.toCharArray()) {
            int i = (int) ch - 'a';
            arr[i]++;
        }

        Arrays.sort(arr);
        int ans = 0;

        for (int i = 25; i >= 0; i--) {
            if (k > 0) {
                k--;
                continue;
            }
            ans += arr[i];
        }
        return ans;

    }
}