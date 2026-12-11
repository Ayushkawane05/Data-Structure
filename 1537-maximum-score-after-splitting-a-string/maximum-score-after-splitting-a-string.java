class Solution {
    public int maxScore(String s) {

        int one = 0, max = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1')
                one++;
        }

        int t = 0, o = 0;
        for (int i = 0; i < n - 1; i++) {
            if (s.charAt(i) == '0')
                t++;
            else
                o++;

            max = Math.max(max, (one - o) + t);

        }
        return max;

    }
}