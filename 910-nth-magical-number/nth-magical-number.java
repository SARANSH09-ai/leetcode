class Solution {
    public int nthMagicalNumber(int n, int a, int b) {
        long mod = 1_000_000_007;
        long lcm = (long) a / gcd(a, b) * b;

        long low = 1, high = (long) n * Math.min(a, b);

        while (low < high) {
            long mid = low + (high - low) / 2;

            long count = mid / a + mid / b - mid / lcm;

            if (count < n) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return (int) (low % mod);
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}