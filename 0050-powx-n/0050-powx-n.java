class Solution {
    public double myPow(double x, int n) {
        double ans = 1.0;
        long rem = n;

        boolean negative = rem < 0;

        if (rem < 0) {
            rem = -rem;
        }

        while (rem > 0) {
            if (rem % 2 == 1) {
                ans *= x;
            }

            x *= x;
            rem /= 2;
        }

        return negative ? 1.0 / ans : ans;
    }
}