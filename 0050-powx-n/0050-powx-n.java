class Solution {
    public double myPow(double x, int n) {
        double ans = 1.0;
        long longN = n;

        if (longN < 0) {
            longN = -longN;
        }

        while (longN > 0) {
            if (longN % 2 == 1) {
                ans = ans * x;
                longN = longN - 1;
            }
            else {
                x = x * x;
                longN = longN / 2;
            }
        }

        if (n < 0) {
            ans = 1.0 / ans;
        }

        return ans;
    }
}