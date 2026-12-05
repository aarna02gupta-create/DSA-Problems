public class CountGoodNumbers {
    long MOD = 1_000_000_007; // field: both methods can use it

    public int countGoodnumbers(long n) {
        long even = (n + 1) / 2; // number of even indices
        long odd = n / 2; // number of odd indices
        long a = power(5, even); // 5^even, already mod
        long b = power(4, odd); // 4^odd, already mod
        return (int) ((a * b) % MOD);
    }

    long power(long x, long p) {
        if (p == 0)
            return 1; // base case: x^0 = 1
        long half = power(x, p / 2); // solve the half-sized problem
        long res = (half * half) % MOD; // square it, mod right away
        if (p % 2 == 1)
            res = (res * x) % MOD; // odd p: one extra x, mod again
        return res;
    }

    public static void main(String[] args) {
        CountGoodNumbers obj = new CountGoodNumbers();
        long n = 4;
        System.out.println("Answer for n = " + n + " is: " + obj.countGoodnumbers(n));
    }
}