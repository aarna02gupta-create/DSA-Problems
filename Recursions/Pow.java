public class Pow {

    public static double pow(double x, long n) {
        if (n < 0) {
            x = 1 / x;
            n = -n;
        }
        return solve(x, n);
    }

    private static double solve(double x, long n) {
        if (n == 0) { // base case
            return 1;
        }
        if (n % 2 == 0) { // even power
            return solve(x * x, n / 2);
        } else { // odd power: one extra x
            return x * solve(x * x, n / 2);
        }
    }

    public static void main(String[] args) {
        double x = 4;
        long n = 0;
        System.out.println("pow(" + x + ", " + n + ") = " + pow(x, n));
    }
}
