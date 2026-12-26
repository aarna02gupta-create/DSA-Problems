public class divideIntegerwithoutoperators {
    public int divide(int dividend, int divisor) {
        // Handle edge cases
        if (dividend == Integer.MIN_VALUE && divisor == -1) { // overflow case
            return Integer.MAX_VALUE;
        }
        boolean negative = (divisor > 0 && dividend < 0) || (divisor < 0 && dividend >= 0); // Determine the sign of the
                                                                                            // result
        long n = Math.abs((long) dividend); // Convert to long to avoid overflow
        long d = Math.abs((long) divisor);
        int ans = 0;
        while (n >= d) {
            int count = 0;
            while (n >= (d << count + 1)) {
                count++;
            }
            ans += 1 << count; // Add the count to the answer
            n -= d << count;

            if (negative) {
                ans = -ans;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        divideIntegerwithoutoperators solution = new divideIntegerwithoutoperators();
        int dividend = 43;
        int divisor = 3;
        int result = solution.divide(dividend, divisor);
        System.out.println("Result: " + solution.divide(dividend, divisor));
    }
}