class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        //ineedtomake a set 
        //keep incrementing till i reduce n to 0
        //n-- when i divisible by a or b or c

        //apparantly my soln got tle
        long A = a, B = b, C = c;
        long lo = 1;
        long hi = (long) n * Math.min(A, Math.min(B, C));

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (count(mid, A, B, C) >= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return (int) lo;
    }

    private long count(long x, long a, long b, long c) {
        long ab = lcmCap(a, b, x);
        long ac = lcmCap(a, c, x);
        long bc = lcmCap(b, c, x);
        long abc = lcmCap(ab, c, x);

        return x / a + x / b + x / c
             - x / ab - x / ac - x / bc
             + x / abc;
    }

    // returns lcm(a,b) if <= cap, otherwise cap + 1
    private long lcmCap(long a, long b, long cap) {
        long g = gcd(a, b);
        long res = a / g;
        if (res > cap / b) return cap + 1;
        return res * b;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
