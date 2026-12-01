class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long A = a, B = b, C = c;
        long ab = lcm(A, B), ac = lcm(A, C), bc = lcm(B, C), abc = lcm(ab, C);
        long i = 1, j = 2000000000L;

        while (i < j) {
            long mid = i + (j - i) / 2;
            long cnt = mid / A + mid / B + mid / C
                    - mid / ab - mid / ac - mid / bc
                    + mid / abc;
            if (cnt >= n)
                j = mid;
            else
                i = mid + 1;

        }
        return (int) j;
    }

    public long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }
}