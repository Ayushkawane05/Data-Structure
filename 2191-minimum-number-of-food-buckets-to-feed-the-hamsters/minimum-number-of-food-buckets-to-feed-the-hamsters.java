class Solution {
    public int minimumBuckets(String st) {
        char[] s = st.toCharArray();
        int ans = 0;
        int n = st.length();

        for (int i = 0; i < s.length; i++) {
            if (s[i] == 'H') {

                if ((i > 0 && s[i - 1] == 'b') || (i + 1 < n && s[i + 1] == 'b')) {
                    continue;
                }

                if (i + 1 < s.length && s[i + 1] == '.') {
                    ans++;
                    s[i + 1] = 'b';

                } else if (i > 0 && s[i - 1] == '.') {
                    s[i - 1] = 'b';
                    ans++;
                } else
                    return -1;
            }
        }
        return ans;
    }
}